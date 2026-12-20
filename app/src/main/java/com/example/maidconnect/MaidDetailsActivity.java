package com.example.maidconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MaidDetailsActivity extends AppCompatActivity {
    TextView tv_pname,tv_paddr,tv_contactno,tv_categery,btnCall,tv_gender,tv_desc,btnmap;
    String name,address,number,category,desc,gender;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maid_details);

        Intent intent= getIntent();
        name=intent.getStringExtra("name");
        address=intent.getStringExtra("address");
        number=intent.getStringExtra("number");
        category=intent.getStringExtra("maidtype");
        desc=intent.getStringExtra("desc");
        gender=intent.getStringExtra("gender");

        btnCall=findViewById(R.id.btnCall);
        tv_pname=findViewById(R.id.tv_pname);
        tv_paddr=findViewById(R.id.tv_paddr);
        tv_contactno=findViewById(R.id.tv_contactno);
        tv_categery=findViewById(R.id.tv_categery);
        tv_gender=findViewById(R.id.tv_gender);
        tv_desc=findViewById(R.id.tv_desc);
        tv_desc=findViewById(R.id.tv_desc);
        btnmap=findViewById(R.id.btnmap);


        tv_pname.setText(name);
        tv_paddr.setText(address);
        tv_contactno.setText(number);
        tv_categery.setText(category);
        tv_desc.setText(desc);
        tv_gender.setText(gender);


        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+number));
                startActivity(intent);
            }
        });


        btnmap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                PackageManager pm = getApplicationContext().getPackageManager();
                boolean isInstalled = isPackageInstalled("com.google.android.apps.maps", pm);

                if (isInstalled == true) {
                    String url = "http://maps.google.com/maps?daddr="+address;
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
                    startActivity(intent);
                }else
                {
                    Toast.makeText(MaidDetailsActivity.this, "Maps Not Installed", Toast.LENGTH_SHORT).show();

                    Uri uri = Uri.parse("market://details?id=com.google.android.apps.maps");
                    Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
                    // To count with Play market backstack, After pressing back button,
                    // to taken back to our application, we need to add following flags to intent.
                    goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY |
                            Intent.FLAG_ACTIVITY_NEW_DOCUMENT |
                            Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
                    try {
                        startActivity(goToMarket);
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("http://play.google.com/store/apps/details?id=com.google.android.apps.maps")));
                    }

                }

            }
        });


    }
    private boolean isPackageInstalled(String packageName, PackageManager packageManager) {

        boolean found = true;

        try {

            packageManager.getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException e) {

            found = false;
        }

        return found;
    }

}