package com.example.asynctask;

import android.os.AsyncTask;
import android.widget.TextView;
import java.util.Random;

public class SimpleAsyncTask extends AsyncTask<Void, Void, String> {

    // Biến để lưu TextView từ MainActivity truyền sang
    private TextView mTextView;

    // Hàm khởi tạo nhận vào TextView để cập nhật giao diện sau này
    public SimpleAsyncTask(TextView tv) {
        mTextView = tv;
    }

    @Override
    protected String doInBackground(Void... voids) {
        // Sinh một số ngẫu nhiên từ 0 đến 10
        Random r = new Random();
        int n = r.nextInt(11);

        // Nhân số đó với 200 để tạo thời gian ngủ (từ 0 đến 2 giây)
        int s = n * 200;

        // Cho luồng nền ngủ (mô phỏng tác vụ nặng chạy ngầm)
        try {
            Thread.sleep(s);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Trả về chuỗi kết quả khi hoàn thành việc "ngủ"
        return "Awake at last after sleeping for " + s + " milliseconds!";
    }

    @Override
    protected void onPostExecute(String result) {
        // Cập nhật chuỗi kết quả lên TextView (hàm này chạy trên UI Thread)
        mTextView.setText(result);
    }
}