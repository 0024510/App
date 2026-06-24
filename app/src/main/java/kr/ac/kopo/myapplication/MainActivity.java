package kr.ac.kopo.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etTargetTime;
    private Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etTargetTime = findViewById(R.id.etTargetTime);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String targetStr = etTargetTime.getText().toString().trim();

                // 간단한 예외 처리 (빈칸 방지)
                if (name.isEmpty() || targetStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "이름과 목표 시간을 모두 입력해주세요.", Toast.LENGTH_SHORT).show();
                    return;
                }

                int targetTime = Integer.parseInt(targetStr);

                // Intent를 통한 데이터 전송 (Activity 1 -> Activity 2)
                Intent intent = new Intent(MainActivity.this, TimerActivity.class);
                intent.putExtra("USER_NAME", name);
                intent.putExtra("TARGET_TIME", targetTime);
                startActivity(intent);
            }
        });
    }
}