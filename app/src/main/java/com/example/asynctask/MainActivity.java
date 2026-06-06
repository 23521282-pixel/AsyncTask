package com.example.asynctask;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Khóa dùng để lưu giữ trạng thái chữ của TextView khi xoay màn hình
    private static final String TEXT_STATE = "currentText";
    private TextView mTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ TextView từ giao diện XML sang code Java
        mTextView = findViewById(R.id.textView1);

        // Nếu ứng dụng bị hủy do xoay màn hình, khôi phục lại chữ cũ
        if (savedInstanceState != null) {
            mTextView.setText(savedInstanceState.getString(TEXT_STATE));
        }
    }

    // Hàm xử lý sự kiện khi click vào nút "Start Task"
    public void startTask(View view) {
        // Đổi chữ hiển thị thành "Napping..." để thông báo ứng dụng đang xử lý ngầm
        mTextView.setText("Napping... ");

        // Khởi tạo và chạy AsyncTask, truyền TextView vào để nó cập nhật
        new SimpleAsyncTask(mTextView).execute();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        // Lưu lại đoạn chữ hiện tại trước khi Activity bị hủy do xoay màn hình
        outState.putString(TEXT_STATE, mTextView.getText().toString());
    }
}