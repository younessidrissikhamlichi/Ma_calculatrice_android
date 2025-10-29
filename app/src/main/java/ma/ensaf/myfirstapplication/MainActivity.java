package ma.ensaf.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editLogin, editPassword;
    Button buttonValidate;
    Toast toast;
    String login, password;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Associations - EditText
        editLogin = findViewById(R.id.etLogin);
        editPassword = findViewById(R.id.etPassword);

        // Boutons
        buttonValidate = findViewById(R.id.bntValidate);

        buttonValidate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                login = editLogin.getText().toString().trim().toLowerCase();
                password = editPassword.getText().toString();
                if (login.equals("youness") && password.equals("abc")) {
                    intent = new Intent(MainActivity.this, MaCalculatrice.class);
                    startActivity(intent);
                } else {
                    toast.makeText(getApplicationContext(), "Login est erroné ou password erroné".toUpperCase(), Toast.LENGTH_LONG).show();
                }





            }
        });

    }
}