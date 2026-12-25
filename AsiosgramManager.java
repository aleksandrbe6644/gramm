package org.telegram.messenger.asiosgram;

import org.telegram.messenger.ApplicationLoader;

import java.io.File;
import java.nio.file.Files;

public class AsiosgramManager {
    public static void init() {
        AsiosgramSettings.init();
        AsiosgramCrypto.init();
        AsiosgramDatabase.getInstance();
    }

    public static void onNewMessage(long dialogId, int messageId, String text, File mediaFile, int ttl, long fromId) {
        if (ttl > 0 && AsiosgramSettings.saveTtlMedia && mediaFile != null) {
            String path = saveMedia(mediaFile, dialogId, messageId, true);
            AsiosgramDatabase.getInstance().insert(dialogId, messageId, "ttl", text, null, path,
                    AsiosgramSettings.encryptMedia, fromId);
        }
    }

    public static void onMessageDeleted(long dialogId, int messageId, String text, File mediaFile, long fromId) {
        if (!AsiosgramSettings.antiDelete) return;
        String path = mediaFile != null ? saveMedia(mediaFile, dialogId, messageId, false) : null;
        AsiosgramDatabase.getInstance().insert(dialogId, messageId, "deleted", text, null, path,
                AsiosgramSettings.encryptMedia && path != null, fromId);
    }

    public static void onMessageEdited(long dialogId, int messageId, String oldText, String newText, long fromId) {
        if (!AsiosgramSettings.antiEdit) return;
        AsiosgramDatabase.getInstance().insert(dialogId, messageId, "edited", oldText, newText, null, false, fromId);
    }

    private static String saveMedia(File file, long dialogId, int msgId, boolean isTtl) {
        try {
            File dir = new File(ApplicationLoader.applicationContext.getFilesDir(), "asiosgram_media");
            if (!dir.exists()) dir.mkdirs();
            File dest = new File(dir, dialogId + "_" + msgId + (isTtl ? "_ttl" : "_del") + ".bin");
            byte[] bytes = Files.readAllBytes(file.toPath());
            if (AsiosgramSettings.encryptMedia) {
                bytes = AsiosgramCrypto.encrypt(bytes).getBytes();
            }
            Files.write(dest.toPath(), bytes);
            return dest.getAbsolutePath();
        } catch (Exception e) {
            return null;
        }
    }
}
