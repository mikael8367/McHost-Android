package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o30 implements y91 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o30 f11154b = new o30(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ o30 f11155c = new o30(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o30 f11156d = new o30(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o30 f11157e = new o30(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o30 f11158f = new o30(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o30 f11159g = new o30(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o30 f11160h = new o30(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ o30 f11161i = new o30(9);
    public static final /* synthetic */ o30 j = new o30(10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ o30 f11162k = new o30(11);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ o30 f11163l = new o30(12);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ o30 f11164m = new o30(13);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ o30 f11165n = new o30(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11166a;

    public /* synthetic */ o30(int i4) {
        this.f11166a = i4;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) throws IOException {
        int i4 = -1;
        String str = "";
        String str2 = null;
        int i10 = 0;
        int i11 = 1;
        switch (this.f11166a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15022hc)).booleanValue()) {
                    u7.k.C.f33314h.f("GetTopicsApiWithRecordObservationActionHandlerUnsampled", th2);
                } else {
                    u7.k.C.f33314h.e("GetTopicsApiWithRecordObservationActionHandler", th2);
                }
                s61 s61Var = v61.f13811b;
                return r41.f(new y4.c(r71.f12346e));
            case 1:
                z7.z.l("Error during loading assets.", (Exception) obj);
                return na1.f10830b;
            case 2:
                Throwable cause = (ExecutionException) obj;
                if (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                return r41.z(cause);
            case 3:
                return r41.z(new ug0(5));
            case 4:
                return r41.f(((ph0) obj).f11654a);
            case 5:
                return na1.f10830b;
            case 6:
                Throwable cause2 = (ExecutionException) obj;
                if (cause2.getCause() != null) {
                    cause2 = cause2.getCause();
                }
                return r41.z(cause2);
            case 7:
                ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
                ky.f9963a.execute(new cr0(i10, (InputStream) obj, parcelFileDescriptorArrCreatePipe[1]));
                return r41.f(parcelFileDescriptor);
            case 8:
                return ((Throwable) obj) instanceof TimeoutException ? r41.f(new im0(Integer.toString(17), i11)) : r41.f(new im0(str2, i11));
            case 9:
                return r41.f(new im0((String) obj, i11));
            case 10:
                n8.b bVar = (n8.b) obj;
                return bVar == null ? r41.f(new um0(str2, i4, i10)) : r41.f(new um0(bVar.f28412a, bVar.f28413b, i10));
            case 11:
                y4.c cVar = (y4.c) obj;
                if (cVar == null) {
                    return r41.f(new um0(str, i11, i11));
                }
                er1 er1VarZ = fr1.z();
                for (y4.d dVar : cVar.f36487a) {
                    cr1 cr1VarZ = dr1.z();
                    int i12 = dVar.f36491c;
                    cr1VarZ.c();
                    ((dr1) cr1VarZ.f6964b).A(i12);
                    long j10 = dVar.f36490b;
                    cr1VarZ.c();
                    ((dr1) cr1VarZ.f6964b).B(j10);
                    long j11 = dVar.f36489a;
                    cr1VarZ.c();
                    ((dr1) cr1VarZ.f6964b).C(j11);
                    dr1 dr1Var = (dr1) cr1VarZ.e();
                    er1VarZ.c();
                    ((fr1) er1VarZ.f6964b).A(dr1Var);
                }
                return r41.f(new um0(Base64.encodeToString(((fr1) er1VarZ.e()).b(), 1), i11, i11));
            case 12:
                n8.b bVar2 = (n8.b) obj;
                int i13 = 2;
                return bVar2 == null ? r41.f(new um0(str2, i4, i13)) : r41.f(new um0(bVar2.f28412a, bVar2.f28413b, i13));
            case 13:
                return na1.f10830b;
            case 14:
                return r41.f("");
            default:
                i01 i01Var = (i01) obj;
                return r41.V(i01Var.zzb(), new pv(i01Var, 8), da1.f7227a);
        }
    }
}
