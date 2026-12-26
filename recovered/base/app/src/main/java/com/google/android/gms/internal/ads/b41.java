package com.google.android.gms.internal.ads;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ClipData f6462a = ClipData.newIntent("", new Intent());

    public static Intent a(Intent intent, int i4) {
        boolean zB = b(0, 17);
        boolean zB2 = b(0, 9);
        boolean zB3 = b(0, 5);
        boolean zB4 = b(0, 3);
        iz.u("Must set component on Intent.", intent.getComponent() != null);
        if (b(0, 1)) {
            iz.u("Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.", !b(i4, 67108864));
        } else {
            iz.u("Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.", b(i4, 67108864));
        }
        Intent intent2 = new Intent(intent);
        if (!b(i4, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!zB4 && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!zB2 && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!zB3 && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!zB && intent2.getClipData() == null) {
                intent2.setClipData(f6462a);
            }
        }
        return intent2;
    }

    public static boolean b(int i4, int i10) {
        return (i4 & i10) == i10;
    }
}
