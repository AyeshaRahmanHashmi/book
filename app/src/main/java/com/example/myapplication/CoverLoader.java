package com.example.myapplication;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import java.io.File;

public class CoverLoader {

    /** Covers stored as "res:<drawable name>" come from your drawables. */
    public static final String RES_PREFIX = "res:";

    public static void load(ImageView target, String coverPath) {
        Context ctx = target.getContext();

        if (coverPath != null && coverPath.startsWith(RES_PREFIX)) {
            int resId = ctx.getResources().getIdentifier(
                    coverPath.substring(RES_PREFIX.length()), "drawable", ctx.getPackageName());
            if (resId != 0) {
                Glide.with(target).load(resId).centerCrop().into(target);
                return;
            }
        } else if (coverPath != null && !coverPath.isEmpty()) {
            File file = new File(coverPath);
            if (file.exists()) {
                Glide.with(target).load(file).centerCrop().into(target);
                return;
            }
        }
        // No cover (or file/drawable missing): show the default
        Glide.with(target).load(R.drawable.book0).centerCrop().into(target);
    }
}