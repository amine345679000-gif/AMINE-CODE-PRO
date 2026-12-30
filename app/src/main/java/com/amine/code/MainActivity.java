package com.amine.code;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import android.text.*;
import java.io.*;

public class MainActivity extends Activity {

    EditText editor;
    TextView output;
    LinearLayout layout;

    int green = Color.rgb(0, 230, 160);
    int dark = Color.rgb(15, 20, 35);

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(16, 20, 16, 16);
        layout.setBackgroundColor(dark);

        TextView title = new TextView(this);
        title.setText("AMINE CODE PRO");
        title.setTextSize(26);
        title.setTextColor(green);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView sub = new TextView(this);
        sub.setText("بيئة البرمجة العربية | AMINE 2.0");
        sub.setTextColor(Color.WHITE);
        sub.setGravity(Gravity.CENTER);
        layout.addView(sub);

        editor = new EditText(this);
        editor.setTextColor(Color.WHITE);
        editor.setHintTextColor(Color.GRAY);
        editor.setHint("اكتب أوامر AMINE هنا...");
        editor.setGravity(Gravity.TOP);
        editor.setTextSize(16);
        editor.setPadding(12, 12, 12, 12);
        editor.setBackgroundColor(Color.rgb(30, 38, 55));

        editor.setText(
            "اطبع \"مرحبا بك في AMINE 2.0\"\n" +
            "كرر 3 \"أنا أتعلم البرمجة\"\n"
        );

        layout.addView(editor,
            new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout buttons = new LinearLayout(this);
        buttons.setOrientation(0);

        Button run = new Button(this);
        run.setText("▶ تشغيل");
        buttons.addView(run,
            new LinearLayout.LayoutParams(0, -2, 1));

        Button save = new Button(this);
        save.setText("حفظ");
        buttons.addView(save,
            new LinearLayout.LayoutParams(0, -2, 1));

        Button open = new Button(this);
        open.setText("فتح");
        buttons.addView(open,
            new LinearLayout.LayoutParams(0, -2, 1));

        layout.addView(buttons);

        TextView label = new TextView(this);
        label.setText("نتائج التنفيذ");
        label.setTextColor(green);
        label.setTextSize(18);
        layout.addView(label);

        ScrollView scroll = new ScrollView(this);

        output = new TextView(this);
        output.setTextColor(Color.WHITE);
        output.setTextSize(15);
        output.setPadding(12, 12, 12, 12);
        output.setBackgroundColor(Color.rgb(30, 38, 55));

        scroll.addView(output);
        layout.addView(scroll,
            new LinearLayout.LayoutParams(-1, 150));

        run.setOnClickListener(v -> execute());
        save.setOnClickListener(v -> saveCode());
        open.setOnClickListener(v -> openCode());

        setContentView(layout);
    }

    void execute() {
        String[] lines = editor.getText().toString().split("\\n");
        StringBuilder result = new StringBuilder();

        try {
            for (String line : lines) {
                line = line.trim();

                if (line.isEmpty()) continue;

                if (line.startsWith("اطبع ")) {
                    result.append(read(line.substring(5))).append("\n");
                }
                else if (line.startsWith("كرر ")) {
                    String rest = line.substring(4).trim();
                    int space = rest.indexOf(' ');

                    if (space < 1)
                        throw new Exception("صيغة كرر غير صحيحة");

                    int count = Integer.parseInt(
                        rest.substring(0, space));

                    if (count < 1 || count > 100)
                        throw new Exception("التكرار بين 1 و100");

                    String value = read(rest.substring(space + 1));

                    for (int i = 0; i < count; i++) {
                        result.append(value).append("\n");
                    }
                }
                else {
                    throw new Exception("أمر غير معروف: " + line);
                }
            }

            output.setText(result.toString());

        } catch (Exception e) {
            output.setText("خطأ: " + e.getMessage());
        }
    }

    String read(String text) {
        text = text.trim();

        if (text.length() >= 2 &&
            text.startsWith("\"") &&
            text.endsWith("\"")) {
            return text.substring(1, text.length() - 1);
        }

        return text;
    }

    void saveCode() {
        try {
            File file = new File(getFilesDir(), "amine.am");
            FileWriter writer = new FileWriter(file);
            writer.write(editor.getText().toString());
            writer.close();

            output.setText("تم حفظ المشروع بنجاح!");

        } catch (Exception e) {
            output.setText("تعذر الحفظ: " + e.getMessage());
        }
    }

    void openCode() {
        try {
            File file = new File(getFilesDir(), "amine.am");

            if (!file.exists()) {
                output.setText("لا يوجد مشروع محفوظ");
                return;
            }

            BufferedReader reader = new BufferedReader(
                new FileReader(file));

            StringBuilder code = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                code.append(line).append("\n");
            }

            reader.close();
            editor.setText(code.toString());
            output.setText("تم فتح المشروع!");

        } catch (Exception e) {
            output.setText("خطأ في فتح المشروع");
        }
    }
}
