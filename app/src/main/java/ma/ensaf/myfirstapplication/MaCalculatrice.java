package ma.ensaf.myfirstapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MaCalculatrice extends AppCompatActivity {

    Button btn1, btn2, btn3, btnequal, btnplus, btntime;
    EditText et1;
    TextView tv1;

    Boolean op = false;

    Toast toast;

    int result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ma_calculatrice);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btnequal = findViewById(R.id.btnequal);
        btnplus = findViewById(R.id.btnplus);
        btntime = findViewById(R.id.btntime);

        et1 = findViewById(R.id.et1);

        tv1 = findViewById(R.id.tv1);

        btnplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String message = et1.getText().toString();
                tv1.setText(message + " +");
                op = true;
            }
        });

        btntime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String message = et1.getText().toString();
                tv1.setText(message + " *");
                op = true;
            }
        });


        btnequal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String val1 = tv1.getText().toString();
                int taille = val1.length();
                String taille1 = String.valueOf(taille);
                String value = val1.substring(0, val1.length() - 2);
                String operand = val1.substring(val1.length() - 1, val1.length());

                switch (operand) {
                    case "+" : result = Integer.parseInt(value) + Integer.parseInt(et1.getText().toString());
                    break;
                    case "-" :
                        result = Integer.parseInt(value) - Integer.parseInt(et1.getText().toString());
                        break;
                    case "*" :
                        result = Integer.parseInt(value) * Integer.parseInt(et1.getText().toString());
                        break;
                    case "/":
                        result = Integer.parseInt(value) / Integer.parseInt(et1.getText().toString());
                        break;
                    default:
                        result = Integer.parseInt(value) + Integer.parseInt(et1.getText().toString());
                }
                String sommefinal =  String.valueOf(result);
                toast.makeText(getApplicationContext(), sommefinal, Toast.LENGTH_LONG).show();
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String tmp = et1.getText().toString();
                if (tmp.equals("0") || op.equals(true)) {
                    et1.setText("1");
                    op = false;
                } else {
                    et1.setText(tmp + "1");
                }

            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String tmp = et1.getText().toString();
                if (tmp.equals("0")) {
                    et1.setText("2");
                } else {
                    et1.setText(tmp + "2");
                }

            }
        });
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String tmp = et1.getText().toString();
                if (tmp.equals("0")) {
                    et1.setText("3");
                } else {
                    et1.setText(tmp + "3");
                }

            }
        });
    }
}