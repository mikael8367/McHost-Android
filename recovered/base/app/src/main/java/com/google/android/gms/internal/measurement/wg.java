package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class wg {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final vg f17772f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vg f17774h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eh f17767a = new eh("cause", Throwable.class, false, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final eh f17768b = new eh("ratelimit_count", Integer.class, false, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final eh f17769c = new eh("sampling_count", Integer.class, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final eh f17770d = new eh("ratelimit_period", qg.class, false, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final eh f17771e = new eh("skipped", Integer.class, false, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final eh f17773g = new eh("forced", Boolean.class, false, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final eh f17775i = new eh("stack_size", lh.class, false, false);

    static {
        boolean z2 = true;
        f17772f = new vg("group_by", Object.class, z2, z2, 0);
        f17774h = new vg("tags", w.class, false, z2, 1);
    }
}
