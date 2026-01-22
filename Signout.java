package com.example.newdemo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Signout extends AppCompatActivity {
    private FirebaseAuth mAuth;
    FirebaseUser currentUser;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signout);

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();
    }

    public void logout(View v) {
        mAuth.signOut();
        currentUser = null;
        Intent in = new Intent(Signout.this, MainActivity.class);
        startActivity(in);
        finish();
    }
    public void logoutfb(View v){
        currentUser = null;
        mAuth.signOut();
        Intent in = new Intent(Signout.this, MainActivity.class);
        startActivity(in);
        finish();
    }
}

