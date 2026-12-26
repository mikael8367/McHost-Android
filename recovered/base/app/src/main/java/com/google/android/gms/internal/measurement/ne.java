package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.ads.tf1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ne {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f17494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17495c;

    public ne(ArrayList arrayList) {
        List list = Collections.EMPTY_LIST;
        this.f17493a = new HashMap();
        this.f17494b = new HashMap();
        this.f17495c = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            cf cfVar = (cf) it.next();
            if (TextUtils.isEmpty(cfVar.zzc())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                cf cfVar2 = (cf) this.f17493a.put(cfVar.zzc(), cfVar);
                if (cfVar2 != null) {
                    String canonicalName = cfVar2.getClass().getCanonicalName();
                    String canonicalName2 = cfVar.getClass().getCanonicalName();
                    throw new IllegalArgumentException(s.f0.q(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                }
            }
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            throw s.f0.l(it2);
        }
        this.f17495c.addAll(list);
    }

    public final Object a(Uri uri, me meVar) {
        return meVar.a(b(uri));
    }

    public final le b(Uri uri) {
        List listJ;
        la.d dVar = la.g.f26565b;
        ea.z.d(4, "initialCapacity");
        Object[] objArr = new Object[4];
        ea.z.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            listJ = la.s.f26582e;
        } else {
            String strSubstring = encodedFragment.substring(10);
            r8.i iVar = new r8.i(new ka.b("+".charAt(0)));
            com.google.android.gms.common.api.internal.m mVar = new com.google.android.gms.common.api.internal.m();
            mVar.f6018a = iVar;
            mVar.f6019b = true;
            mVar.f6021d = ka.c.f25513e;
            mVar.f6020c = Integer.MAX_VALUE;
            strSubstring.getClass();
            listJ = la.g.j(new tf1(mVar, strSubstring));
        }
        int size = listJ.size();
        int i4 = 0;
        int i10 = 0;
        while (i4 < size) {
            String str = (String) listJ.get(i4);
            Matcher matcher = ze.f17874a.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Invalid fragment spec: ".concat(String.valueOf(str)));
            }
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i11 = i10 + 1;
            if (objArrCopyOf.length < i11) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, la.a.b(objArrCopyOf.length, i11));
            }
            objArrCopyOf[i10] = strGroup;
            i4++;
            i10++;
        }
        la.s sVarI = la.g.i(objArrCopyOf, i10);
        if (sVarI.f26584d > 0) {
            String str2 = (String) sVarI.get(0);
            if (this.f17494b.get(str2) != null) {
                throw new ClassCastException();
            }
            String strValueOf = String.valueOf(uri);
            throw new androidx.datastore.preferences.protobuf.l(s.f0.q(new StringBuilder(str2.length() + 40 + strValueOf.length()), "Requested transform isn't registered: ", str2, ": ", strValueOf));
        }
        la.g gVarM = la.g.i(objArr, 0).m();
        le leVar = new le();
        String scheme = uri.getScheme();
        cf cfVar = (cf) this.f17493a.get(scheme);
        if (cfVar == null) {
            throw new androidx.datastore.preferences.protobuf.l(l.c.h("Requested backend isn't registered: ", scheme));
        }
        leVar.f17426a = cfVar;
        leVar.f17428c = this.f17495c;
        leVar.f17427b = gVarM;
        if (!gVarM.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str3 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = gVarM.listIterator(gVarM.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous() != null) {
                        throw new ClassCastException();
                    }
                }
                arrayList.set(arrayList.size() - 1, str3);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        leVar.f17429d = uri;
        le leVar2 = new le();
        leVar2.f17426a = leVar.f17426a;
        leVar2.f17427b = leVar.f17427b;
        leVar2.f17428c = leVar.f17428c;
        leVar2.f17429d = leVar.f17429d;
        return leVar2;
    }
}
