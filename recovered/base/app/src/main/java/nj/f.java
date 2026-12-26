package nj;

import bb.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f28495d;

    public f(String str, ArrayList arrayList, bj.a aVar, bj.a aVar2) {
        super(aVar, aVar2);
        this.f28494c = str;
        if (arrayList == null || arrayList.size() == 2) {
            this.f28495d = arrayList;
        } else {
            throw new m("Two strings must be provided instead of " + arrayList.size(), 1);
        }
    }

    @Override // nj.k
    public final int a() {
        return 7;
    }
}
