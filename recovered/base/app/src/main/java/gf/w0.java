package gf;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SimpleDateFormat f22823b;

    public /* synthetic */ w0(SimpleDateFormat simpleDateFormat, int i4) {
        this.f22822a = i4;
        this.f22823b = simpleDateFormat;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f22822a;
        SimpleDateFormat simpleDateFormat = this.f22823b;
        xe.b it = (xe.b) obj;
        switch (i4) {
            case 0:
                Set set = l2.Q1;
                kotlin.jvm.internal.m.f(it, "it");
                return "[" + simpleDateFormat.format(new Date(it.f35939c)) + "] " + it.f35937a;
            default:
                kotlin.jvm.internal.m.f(it, "it");
                return "[" + simpleDateFormat.format(new Date(it.f35939c)) + "] " + it.f35937a;
        }
    }
}
