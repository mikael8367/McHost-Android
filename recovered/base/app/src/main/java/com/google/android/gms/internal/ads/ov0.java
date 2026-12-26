package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ov0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f11408b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11409a = new ArrayList();

    public final void a(View view, yu0 yu0Var) {
        nv0 nv0Var;
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
        if (!f11408b.matcher("Ad overlay").matches()) {
            throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
        }
        ArrayList arrayList = this.f11409a;
        int size = arrayList.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                nv0Var = null;
                break;
            } else {
                Object obj = arrayList.get(i4);
                i4++;
                nv0Var = (nv0) obj;
            }
        } while (nv0Var.f11007a.get() != view);
        if (nv0Var == null) {
            arrayList.add(new nv0(view, yu0Var));
        }
    }
}
