package com.amine.code;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 30, 24, 24);
        layout.setBackgroundColor(Color.rgb(15, 20, 35));

        TextView title = new TextView(this);
        title.setText("AMINE CODE PRO");
        title.setTextSize(27);
        title.setTextColor(Color.rgb(0, 220, 160));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("بيئة البرمجة العربية");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        EditText editor = new EditText(this);
        editor.setHint("اكتب كودك هنا...");
        editor.setTextColor(Color.WHITE);
        editor.setHintTextColor(Color.GRAY);
        editor.setGravity(Gravity.TOP);
        editor.setMinLines(8);
        editor.setBackgroundColor(Color.rgb(30, 38, 55));

        LinearLayout.LayoutParams editorParams =
            new LinearLayout.LayoutParams(
                -1, 0, 1
            );
        editorParams.setMargins(0, 25, 0, 20);
        layout.addView(editor, editorParams);

        Button run = new Button(this);
        run.setText("تشغيل");
        layout.addView(run);

        TextView result = new TextView(this);
        result.setText("مرحباً بك في AMINE CODE PRO");
        result.setTextColor(Color.WHITE);
        result.setTextSize(16);
        result.setPadding(10, 20, 10, 20);
        layout.addView(result);

        run.setOnClickListener(v -> {
            String code = editor.getText().toString();

            if (code.trim().isEmpty()) {
                result.setText("اكتب كوداً أولاً!");
            } else {
                result.setText(
                    "تم استلام الكود بنجاح!\n" +
                    "محرك لغة AMINE قيد التطوير."
                );
            }
        });

        setContentView(layout);
    }
}

