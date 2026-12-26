package i0;

import android.content.Context;
import android.view.ViewGroup;
import com.fatfrog.mchost.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f23571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f23572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.f f23573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23574e;

    public k(Context context) {
        super(context);
        this.f23570a = 5;
        ArrayList arrayList = new ArrayList();
        this.f23571b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f23572c = arrayList2;
        this.f23573d = new com.google.android.gms.internal.p000firebaseauthapi.f(16);
        setClipChildren(false);
        l lVar = new l(context);
        addView(lVar);
        arrayList.add(lVar);
        arrayList2.add(lVar);
        this.f23574e = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
    }
}
