package com.example.flagquest;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;

public class LifeCycleFlag7Helper {

    public static void LaunchItent(Context context){
        String packageName = "io.hextree.attacksurface";
        String activityName = "activities.Flag7Activity";
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, packageName + "." + activityName));
        intent.setData(Uri.parse("https://app.hextree.io/map/android"));
        intent.setAction("OPEN");
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);

        new Handler().postDelayed((Runnable) () -> {
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(packageName, packageName + "." + activityName));
            intent2.setData(Uri.parse("https://app.hextree.io/map/android"));
            intent2.setAction("REOPEN");
            intent2.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            context.startActivity(intent2);
            }, 2000); //tive que aumentar o tempo por causa do celular batata
    }
}
