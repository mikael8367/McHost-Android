package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uw1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f13704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f13705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dv f13706c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw1(dv dvVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f13706c = dvVar;
        this.f13704a = contentResolver;
        this.f13705b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        this.f13706c.l();
    }
}
