package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.android.gms.internal.ads.p20;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hf implements pa.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p20 f17287b;

    public /* synthetic */ hf(p20 p20Var, int i4) {
        this.f17286a = i4;
        this.f17287b = p20Var;
    }

    @Override // pa.z
    public final ListenableFuture apply(Object obj) throws IOException {
        ListenableFuture listenableFuture;
        switch (this.f17286a) {
            case 0:
                p20 p20Var = this.f17287b;
                synchronized (p20Var.f11501h) {
                    listenableFuture = (ListenableFuture) p20Var.j;
                    break;
                }
                return listenableFuture;
            case 1:
                p20 p20Var2 = this.f17287b;
                return pa.m0.d(p20Var2.d((Uri) pa.m0.b((ListenableFuture) p20Var2.f11495b)));
            case 2:
                p20 p20Var3 = this.f17287b;
                p20Var3.e((Uri) pa.m0.b((ListenableFuture) p20Var3.f11495b), obj);
                return pa.p0.f29868b;
            default:
                p20 p20Var4 = this.f17287b;
                Uri uri = (Uri) obj;
                Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".bak")).build();
                try {
                    ne neVar = (ne) p20Var4.f11498e;
                    le leVarB = neVar.b(uriBuild);
                    if (leVarB.f17426a.b(leVarB.f17429d)) {
                        le leVarB2 = neVar.b(uriBuild);
                        le leVarB3 = neVar.b(uri);
                        cf cfVar = leVarB2.f17426a;
                        if (cfVar != leVarB3.f17426a) {
                            throw new androidx.datastore.preferences.protobuf.l("Cannot rename file across backends");
                        }
                        cfVar.f(leVarB2.f17429d, leVarB3.f17429d);
                    }
                    return pa.p0.f29868b;
                } catch (IOException e10) {
                    return pa.m0.c(e10);
                }
        }
    }
}
