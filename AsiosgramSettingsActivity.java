package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import org.telegram.messenger.asiosgram.AsiosgramSettings;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;

public class AsiosgramSettingsActivity extends BaseFragment {
    @Override
    public View createView(Context context) {
        actionBar.setTitle("Asiosgram");
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) finishFragment();
            }
        });

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);

        layout.addView(makeSwitch(context, "Анти-удаление", AsiosgramSettings.antiDelete, (buttonView, isChecked) -> {
            AsiosgramSettings.antiDelete = isChecked;
            AsiosgramSettings.save();
        }));
        layout.addView(makeSwitch(context, "Сохранение исчезающих медиа", AsiosgramSettings.saveTtlMedia, (buttonView, isChecked) -> {
            AsiosgramSettings.saveTtlMedia = isChecked;
            AsiosgramSettings.save();
        }));
        layout.addView(makeSwitch(context, "Анти-редактирование", AsiosgramSettings.antiEdit, (buttonView, isChecked) -> {
            AsiosgramSettings.antiEdit = isChecked;
            AsiosgramSettings.save();
        }));
        layout.addView(makeSwitch(context, "Шифрование медиа (AES-256-GCM)", AsiosgramSettings.encryptMedia, (buttonView, isChecked) -> {
            AsiosgramSettings.encryptMedia = isChecked;
            AsiosgramSettings.save();
        }));

        fragmentView = layout;
        return fragmentView;
    }

    private View makeSwitch(Context ctx, String title, boolean checked, android.widget.CompoundButton.OnCheckedChangeListener listener) {
        LinearLayout row = new LinearLayout(ctx);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, 16, 0, 16);
        TextView tv = new TextView(ctx);
        tv.setText(title);
        tv.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        tv.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        Switch sw = new Switch(ctx);
        sw.setChecked(checked);
        sw.setOnCheckedChangeListener(listener);
        row.addView(tv);
        row.addView(sw);
        return row;
    }
}
