package org.telegram.messenger.asiosgram;

import android.content.Context;
import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

public class AsiosgramSettings {
    private static final String PREFS = "asiosgram_prefs";
    private static SharedPreferences prefs;

    public static boolean antiDelete = true;
    public static boolean saveTtlMedia = true;
    public static boolean antiEdit = true;
    public static boolean encryptMedia = false;

    public static void init() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            load();
        }
    }

    public static void load() {
        if (prefs == null) init();
        antiDelete = prefs.getBoolean("anti_delete", true);
        saveTtlMedia = prefs.getBoolean("save_ttl", true);
        antiEdit = prefs.getBoolean("anti_edit", true);
        encryptMedia = prefs.getBoolean("encrypt_media", false);
    }

    public static void save() {
        if (prefs == null) init();
        prefs.edit()
                .putBoolean("anti_delete", antiDelete)
                .putBoolean("save_ttl", saveTtlMedia)
                .putBoolean("anti_edit", antiEdit)
                .putBoolean("encrypt_media", encryptMedia)
                .apply();
    }
}
