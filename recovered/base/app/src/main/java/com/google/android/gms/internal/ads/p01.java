package com.google.android.gms.internal.ads;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f11463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11465i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11466k;

    public final void a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f11457a++;
            this.f11463g = 0.0d;
            this.f11461e = motionEvent.getRawX();
            this.f11462f = motionEvent.getRawY();
            this.f11464h = motionEvent.getX();
            this.f11465i = motionEvent.getY();
            this.j = motionEvent.getRawX();
            this.f11466k = motionEvent.getRawY();
            return;
        }
        if (action == 1) {
            this.f11459c++;
            this.f11463g = Math.hypot(((double) motionEvent.getRawX()) - this.f11461e, ((double) motionEvent.getRawY()) - this.f11462f) + this.f11463g;
            this.f11461e = motionEvent.getRawX();
            this.f11462f = motionEvent.getRawY();
            return;
        }
        if (action != 2) {
            if (action != 3) {
                return;
            }
            this.f11460d++;
            return;
        }
        this.f11458b += (long) (motionEvent.getHistorySize() + 1);
        this.f11463g = Math.hypot(((double) motionEvent.getRawX()) - this.f11461e, ((double) motionEvent.getRawY()) - this.f11462f) + this.f11463g;
        this.f11461e = motionEvent.getRawX();
        this.f11462f = motionEvent.getRawY();
    }
}
