package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.lq1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements Iterable, x5, t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f17351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeMap f17352b;

    public j1() {
        this.f17351a = new TreeMap();
        this.f17352b = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final void a(String str, x5 x5Var) {
        TreeMap treeMap = this.f17352b;
        if (x5Var == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, x5Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final boolean b(String str) {
        return "length".equals(str) || this.f17352b.containsKey(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0209  */
    /* JADX WARN: Code duplicated, block: B:103:0x0213  */
    /* JADX WARN: Code duplicated, block: B:105:0x0218  */
    /* JADX WARN: Code duplicated, block: B:107:0x023c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0244  */
    /* JADX WARN: Code duplicated, block: B:111:0x024f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0270  */
    /* JADX WARN: Code duplicated, block: B:114:0x0276  */
    /* JADX WARN: Code duplicated, block: B:118:0x0285 A[LOOP:2: B:116:0x0280->B:118:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0294  */
    /* JADX WARN: Code duplicated, block: B:122:0x029a  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:143:0x0302  */
    /* JADX WARN: Code duplicated, block: B:145:0x030c  */
    /* JADX WARN: Code duplicated, block: B:147:0x031f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x0340 A[LOOP:3: B:151:0x033e->B:152:0x0340, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0350  */
    /* JADX WARN: Code duplicated, block: B:156:0x0358  */
    /* JADX WARN: Code duplicated, block: B:158:0x036f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0376  */
    /* JADX WARN: Code duplicated, block: B:164:0x0382  */
    /* JADX WARN: Code duplicated, block: B:172:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:174:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e0 A[LOOP:5: B:179:0x03de->B:180:0x03e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x0407  */
    /* JADX WARN: Code duplicated, block: B:185:0x040f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0419  */
    /* JADX WARN: Code duplicated, block: B:189:0x041c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0422  */
    /* JADX WARN: Code duplicated, block: B:197:0x043f  */
    /* JADX WARN: Code duplicated, block: B:198:0x0442  */
    /* JADX WARN: Code duplicated, block: B:201:0x044e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0456  */
    /* JADX WARN: Code duplicated, block: B:206:0x0462  */
    /* JADX WARN: Code duplicated, block: B:208:0x046c  */
    /* JADX WARN: Code duplicated, block: B:210:0x0476  */
    /* JADX WARN: Code duplicated, block: B:212:0x048d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0493  */
    /* JADX WARN: Code duplicated, block: B:216:0x0499  */
    /* JADX WARN: Code duplicated, block: B:218:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:220:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:222:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:224:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:226:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:228:0x04d4 A[LOOP:6: B:225:0x04be->B:228:0x04d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:234:0x04f2 A[LOOP:7: B:232:0x04ec->B:234:0x04f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x0516 A[LOOP:8: B:236:0x0510->B:238:0x0516, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:241:0x053b  */
    /* JADX WARN: Code duplicated, block: B:243:0x0543  */
    /* JADX WARN: Code duplicated, block: B:245:0x054d  */
    /* JADX WARN: Code duplicated, block: B:248:0x056b  */
    /* JADX WARN: Code duplicated, block: B:250:0x0587  */
    /* JADX WARN: Code duplicated, block: B:252:0x0591  */
    /* JADX WARN: Code duplicated, block: B:255:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:256:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:259:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:261:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:263:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:272:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:274:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:276:0x0607  */
    /* JADX WARN: Code duplicated, block: B:279:0x060e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0614  */
    /* JADX WARN: Code duplicated, block: B:283:0x061a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0622  */
    /* JADX WARN: Code duplicated, block: B:287:0x0628  */
    /* JADX WARN: Code duplicated, block: B:289:0x062e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0650  */
    /* JADX WARN: Code duplicated, block: B:292:0x065c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0662  */
    /* JADX WARN: Code duplicated, block: B:297:0x0676  */
    /* JADX WARN: Code duplicated, block: B:299:0x0694  */
    /* JADX WARN: Code duplicated, block: B:302:0x069d A[LOOP:10: B:300:0x0695->B:302:0x069d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:305:0x06b5 A[LOOP:11: B:305:0x06b5->B:321:0x0707, LOOP_START, PHI: r6 r32
      0x06b5: PHI (r6v7 int) = (r6v6 int), (r6v8 int) binds: [B:304:0x06b3, B:321:0x0707] A[DONT_GENERATE, DONT_INLINE]
      0x06b5: PHI (r32v1 java.util.TreeMap) = (r32v0 java.util.TreeMap), (r32v4 java.util.TreeMap) binds: [B:304:0x06b3, B:321:0x0707] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:307:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:309:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:311:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:313:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:314:0x06db  */
    /* JADX WARN: Code duplicated, block: B:316:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:318:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:326:0x072f A[ADDED_TO_REGION, LOOP:13: B:326:0x072f->B:327:0x0731, LOOP_START, PHI: r0
      0x072f: PHI (r0v34 int) = (r0v33 int), (r0v35 int) binds: [B:296:0x0674, B:327:0x0731] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:327:0x0731 A[LOOP:13: B:326:0x072f->B:327:0x0731, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x0743  */
    /* JADX WARN: Code duplicated, block: B:331:0x074b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0751  */
    /* JADX WARN: Code duplicated, block: B:335:0x075e  */
    /* JADX WARN: Code duplicated, block: B:337:0x0774  */
    /* JADX WARN: Code duplicated, block: B:339:0x077a  */
    /* JADX WARN: Code duplicated, block: B:341:0x0780  */
    /* JADX WARN: Code duplicated, block: B:344:0x079d A[LOOP:14: B:342:0x0797->B:344:0x079d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:346:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:348:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:350:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:352:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:354:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:356:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:361:0x07fd A[LOOP:16: B:359:0x07f7->B:361:0x07fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:366:0x0821  */
    /* JADX WARN: Code duplicated, block: B:368:0x0829  */
    /* JADX WARN: Code duplicated, block: B:370:0x0839  */
    /* JADX WARN: Code duplicated, block: B:380:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x0727 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x070c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x06fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x0818 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x0814 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x07f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x012b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:63:0x0176  */
    /* JADX WARN: Code duplicated, block: B:65:0x017c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    /* JADX WARN: Code duplicated, block: B:68:0x0188  */
    /* JADX WARN: Code duplicated, block: B:69:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01da  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:99:0x0203  */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02e5, code lost:
    
        if (com.google.android.gms.internal.measurement.za.e(r7, r2, (com.google.android.gms.internal.measurement.w5) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).h() != r7.h()) goto L170;
     */
    @Override // com.google.android.gms.internal.measurement.x5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.x5 d(java.lang.String r38, com.google.android.gms.internal.measurement.w7 r39, java.util.ArrayList r40) {
        /*
            Method dump skipped, instruction units count: 2196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.j1.d(java.lang.String, com.google.android.gms.internal.measurement.w7, java.util.ArrayList):com.google.android.gms.internal.measurement.x5");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        if (h() != j1Var.h()) {
            return false;
        }
        TreeMap treeMap = this.f17351a;
        if (treeMap.isEmpty()) {
            return j1Var.f17351a.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!j(iIntValue).equals(j1Var.j(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    public final List f() {
        ArrayList arrayList = new ArrayList(h());
        for (int i4 = 0; i4 < h(); i4++) {
            arrayList.add(j(i4));
        }
        return arrayList;
    }

    public final Iterator g() {
        return this.f17351a.keySet().iterator();
    }

    public final int h() {
        TreeMap treeMap = this.f17351a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final int hashCode() {
        return this.f17351a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        j1 j1Var = new j1();
        for (Map.Entry entry : this.f17351a.entrySet()) {
            boolean z2 = entry.getValue() instanceof t5;
            TreeMap treeMap = j1Var.f17351a;
            if (z2) {
                treeMap.put((Integer) entry.getKey(), (x5) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((x5) entry.getValue()).i());
            }
        }
        return j1Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new lq1(this);
    }

    public final x5 j(int i4) {
        x5 x5Var;
        if (i4 < h()) {
            return (!l(i4) || (x5Var = (x5) this.f17351a.get(Integer.valueOf(i4))) == null) ? x5.f17787p : x5Var;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void k(int i4, x5 x5Var) {
        if (i4 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(s.f0.m(i4, "Out of bounds index: ", new StringBuilder(String.valueOf(i4).length() + 21)));
        }
        TreeMap treeMap = this.f17351a;
        if (x5Var == null) {
            treeMap.remove(Integer.valueOf(i4));
        } else {
            treeMap.put(Integer.valueOf(i4), x5Var);
        }
    }

    public final boolean l(int i4) {
        if (i4 >= 0) {
            TreeMap treeMap = this.f17351a;
            if (i4 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i4));
            }
        }
        throw new IndexOutOfBoundsException(s.f0.m(i4, "Out of bounds index: ", new StringBuilder(String.valueOf(i4).length() + 21)));
    }

    @Override // com.google.android.gms.internal.measurement.t5
    public final x5 m(String str) {
        x5 x5Var;
        if ("length".equals(str)) {
            return new k3(Double.valueOf(h()));
        }
        return (!b(str) || (x5Var = (x5) this.f17352b.get(str)) == null) ? x5.f17787p : x5Var;
    }

    public final void n(int i4) {
        TreeMap treeMap = this.f17351a;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i4 > iIntValue || i4 < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i4));
        if (i4 == iIntValue) {
            int i10 = i4 - 1;
            Integer numValueOf = Integer.valueOf(i10);
            if (treeMap.containsKey(numValueOf) || i10 < 0) {
                return;
            }
            treeMap.put(numValueOf, x5.f17787p);
            return;
        }
        while (true) {
            i4++;
            if (i4 > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i4);
            x5 x5Var = (x5) treeMap.get(numValueOf2);
            if (x5Var != null) {
                treeMap.put(Integer.valueOf(i4 - 1), x5Var);
                treeMap.remove(numValueOf2);
            }
        }
    }

    public final String o(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.f17351a.isEmpty()) {
            int i4 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i4 >= h()) {
                    break;
                }
                x5 x5VarJ = j(i4);
                sb2.append(str2);
                if (!(x5VarJ instanceof b6) && !(x5VarJ instanceof v5)) {
                    sb2.append(x5VarJ.zzc());
                }
                i4++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    public final String toString() {
        return o(",");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        return o(",");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        TreeMap treeMap = this.f17351a;
        if (treeMap.size() == 1) {
            return j(0).zzd();
        }
        return treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return new k0(this, this.f17351a.keySet().iterator(), this.f17352b.keySet().iterator());
    }

    public j1(List list) {
        this();
        if (list != null) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                k(i4, (x5) list.get(i4));
            }
        }
    }
}
