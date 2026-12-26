package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class df0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7262a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    public final synchronized void a(int i4, long j, long j10) {
        int iIntValue;
        ArrayDeque arrayDeque;
        Long l10;
        try {
            ul ulVar = yl.X8;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                if (i4 == 2) {
                    byte b10 = (byte) (((byte) 1) | 2);
                    if (b10 != 3) {
                        StringBuilder sb2 = new StringBuilder();
                        if ((b10 & 1) == 0) {
                            sb2.append(" id");
                        }
                        if ((b10 & 2) == 0) {
                            sb2.append(" eventType");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                    }
                    cf0 cf0Var = new cf0(1, j);
                    ConcurrentHashMap concurrentHashMap = this.f7262a;
                    ArrayDeque arrayDeque2 = (ArrayDeque) concurrentHashMap.get(cf0Var);
                    if (arrayDeque2 != null && !arrayDeque2.isEmpty()) {
                        arrayDeque2.removeFirst();
                        if (arrayDeque2.isEmpty()) {
                            concurrentHashMap.remove(cf0Var);
                        }
                    }
                    i4 = 2;
                }
                byte b11 = (byte) (((byte) 1) | 2);
                if (b11 != 3) {
                    StringBuilder sb3 = new StringBuilder();
                    if ((b11 & 1) == 0) {
                        sb3.append(" id");
                    }
                    if ((b11 & 2) == 0) {
                        sb3.append(" eventType");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb3.toString()));
                }
                cf0 cf0Var2 = new cf0(i4, j);
                if (i4 == 0) {
                    iIntValue = 0;
                } else if (i4 == 1) {
                    iIntValue = ((Integer) rVar.f34169c.a(yl.f14970e9)).intValue();
                } else if (i4 == 2) {
                    iIntValue = ((Integer) rVar.f34169c.a(yl.f14988f9)).intValue();
                } else if (i4 != 3) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) rVar.f34169c.a(yl.f15003g9)).intValue();
                }
                if (iIntValue > 0) {
                    ConcurrentHashMap concurrentHashMap2 = this.f7262a;
                    ArrayDeque arrayDeque3 = (ArrayDeque) concurrentHashMap2.get(cf0Var2);
                    if (arrayDeque3 == null) {
                        arrayDeque3 = new ArrayDeque();
                        concurrentHashMap2.put(cf0Var2, arrayDeque3);
                    }
                    arrayDeque3.addLast(Long.valueOf(j10));
                    while (arrayDeque3.size() > iIntValue) {
                        arrayDeque3.removeFirst();
                    }
                    b();
                    int iIntValue2 = ((Integer) v7.r.f34166e.f34169c.a(yl.f15019h9)).intValue();
                    if (iIntValue2 <= 0) {
                        concurrentHashMap2.clear();
                        return;
                    }
                    while (true) {
                        Iterator it = concurrentHashMap2.values().iterator();
                        int size = 0;
                        while (it.hasNext()) {
                            size += ((ArrayDeque) it.next()).size();
                        }
                        if (size <= iIntValue2) {
                            break;
                        }
                        if (!concurrentHashMap2.isEmpty()) {
                            Long l11 = Long.MAX_VALUE;
                            Map.Entry entry = null;
                            for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
                                ArrayDeque arrayDeque4 = (ArrayDeque) entry2.getValue();
                                if (!arrayDeque4.isEmpty() && (l10 = (Long) arrayDeque4.peekFirst()) != null && l10.longValue() < l11.longValue()) {
                                    entry = entry2;
                                    l11 = l10;
                                }
                            }
                            if (entry != null && (arrayDeque = (ArrayDeque) entry.getValue()) != null && !arrayDeque.isEmpty()) {
                                arrayDeque.removeFirst();
                                if (arrayDeque.isEmpty()) {
                                    concurrentHashMap2.remove(entry.getKey());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    public final void b() {
        long jLongValue;
        u7.k.C.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = this.f7262a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            cf0 cf0Var = (cf0) entry.getKey();
            ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
            int i4 = cf0Var.f6865b;
            if (i4 == 0) {
                jLongValue = 0;
            } else if (i4 == 1) {
                jLongValue = ((Long) v7.r.f34166e.f34169c.a(yl.f14916b9)).longValue();
            } else if (i4 == 2) {
                jLongValue = ((Long) v7.r.f34166e.f34169c.a(yl.f14934c9)).longValue();
            } else if (i4 != 3) {
                jLongValue = 0;
            } else {
                jLongValue = ((Long) v7.r.f34166e.f34169c.a(yl.f14952d9)).longValue();
            }
            if (jLongValue == 0) {
                it.remove();
                jLongValue = 0;
            }
            if (jLongValue > 0) {
                Iterator it2 = arrayDeque.iterator();
                while (it2.hasNext() && jCurrentTimeMillis - ((Long) it2.next()).longValue() > jLongValue) {
                    it2.remove();
                }
                if (arrayDeque.isEmpty()) {
                    it.remove();
                }
            }
        }
    }
}
