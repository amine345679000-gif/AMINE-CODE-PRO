package com.amine.code;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.regex.*;

public class MainActivity extends Activity {

    EditText editor;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 25, 20, 20);
        layout.setBackgroundColor(Color.rgb(15, 20, 35));

        TextView title = new TextView(this);
        title.setText("AMINE CODE PRO");
        title.setTextSize(26);
        title.setTextColor(Color.rgb(0, 220, 160));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("لغة البرمجة AMINE");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        editor = new EditText(this);
        editor.setTextColor(Color.WHITE);
        editor.setHintTextColor(Color.GRAY);
        editor.setHint("اكتب أوامر AMINE هنا");
        editor.setGravity(Gravity.TOP);
        editor.setTextSize(16);
        editor.setPadding(12, 12, 12, 12);
        editor.setBackgroundColor(Color.rgb(30, 38, 55));

        editor.setText(
            "اطبع \"مرحبا بك في لغة AMINE\"\n" +
            "كرر 3 \"أنا أتعلم البرمجة\""
        );

        LinearLayout.LayoutParams ep =
            new LinearLayout.LayoutParams(-1, 0, 1);
        ep.setMargins(0, 20, 0, 15);
        layout.addView(editor, ep);

        Button run = new Button(this);
        run.setText("▶ تشغيل الكود");
        layout.addView(run);

        TextView outputTitle = new TextView(this);
        outputTitle.setText("نتائج التنفيذ:");
        outputTitle.setTextColor(Color.rgb(0, 220, 160));
        outputTitle.setTextSize(18);
        layout.addView(outputTitle);

        result = new TextView(this);
        result.setTextColor(Color.WHITE);
        result.setTextSize(15);
        result.setPadding(12, 15, 12, 15);
        result.setBackgroundColor(Color.rgb(30, 38, 55));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(result);

        layout.addView(scroll,
            new LinearLayout.LayoutParams(-1, 150));

        run.setOnClickListener(v -> executeCode());

        setContentView(layout);
    }

    private void executeCode() {

        String code = editor.getText().toString();
        StringBuilder output = new StringBuilder();

        String[] lines = code.split("\\r?\\n");

        try {
            for (String line : lines) {

                line = line.trim();

                if (line.isEmpty()) continue;

                if (line.startsWith("اطبع ")) {

                    String text = line.substring(5).trim();
                    output.append(readText(text)).append("\n");

                } else if (line.startsWith("كرر ")) {

                    String rest = line.substring(4).trim();
                    int space = rest.indexOf(' ');

                    if (space == -1) {
                        throw new Exception("صيغة أمر كرر غير صحيحة");
                    }

                    int count = Integer.parseInt(
                        rest.substring(0, space)
                    );

                    String text = readText(
                        rest.substring(space + 1).trim()
                    );

                    if (count < 1 || count > 100) {
                        throw new Exception(
                            "التكرار يجب أن يكون بين 1 و100"
                        );
                    }

                    for (int i = 0; i < count; i++) {
                        output.append(text).append("\n");
                    }

                } else {
                    throw new Exception(
                        "أمر غير معروف: " + line
                    );
                }
            }

            result.setText(output.toString());

        } catch (Exception e) {
            result.setText("خطأ في الكود:\n" + e.getMessage());
        }
    }

    private String readText(String text) {

        if (text.startsWith("\"") &&
            text.endsWith("\"") &&
            text.length() >= 2) {

            return text.substring(1, text.length() - 1);
        }

        return text;
    }
}
