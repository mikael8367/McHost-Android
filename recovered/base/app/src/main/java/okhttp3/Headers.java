package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.jvm.internal.m;
import lg.a;
import okhttp3.internal.Util;
import sg.k;
import vf.g;
import wf.r;
import x8.b;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Headers implements Iterable<g>, a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f28949b = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f28950a;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f28951a = new ArrayList(20);

        public final void a(String name, String value) {
            m.f(name, "name");
            m.f(value, "value");
            Headers.f28949b.getClass();
            Companion.a(name);
            Companion.b(value, name);
            b(name, value);
        }

        public final void b(String name, String value) {
            m.f(name, "name");
            m.f(value, "value");
            ArrayList arrayList = this.f28951a;
            arrayList.add(name);
            arrayList.add(k.V0(value).toString());
        }

        public final void c(String name, String value) {
            m.f(name, "name");
            m.f(value, "value");
            Headers.f28949b.getClass();
            Companion.a(name);
            b(name, value);
        }

        public final Headers d() {
            return new Headers((String[]) this.f28951a.toArray(new String[0]));
        }

        public final void e(String name) {
            m.f(name, "name");
            int i4 = 0;
            while (true) {
                ArrayList arrayList = this.f28951a;
                if (i4 >= arrayList.size()) {
                    return;
                }
                if (name.equalsIgnoreCase((String) arrayList.get(i4))) {
                    arrayList.remove(i4);
                    arrayList.remove(i4);
                    i4 -= 2;
                }
                i4 += 2;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static void a(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(Util.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i4), str).toString());
                }
            }
        }

        public static void b(String str, String str2) {
            int length = str.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Util.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i4), str2));
                    sb2.append(Util.p(str2) ? "" : ": ".concat(str));
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        public static Headers c(String... strArr) {
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i4 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr2[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr2[i10] = k.V0(str).toString();
            }
            int i11 = e0.i(0, strArr2.length - 1, 2);
            if (i11 >= 0) {
                while (true) {
                    String str2 = strArr2[i4];
                    String str3 = strArr2[i4 + 1];
                    a(str2);
                    b(str3, str2);
                    if (i4 == i11) {
                        break;
                    }
                    i4 += 2;
                }
            }
            return new Headers(strArr2);
        }

        private Companion() {
        }
    }

    public Headers(String[] strArr) {
        this.f28950a = strArr;
    }

    public final String a(String name) {
        m.f(name, "name");
        f28949b.getClass();
        String[] strArr = this.f28950a;
        int length = strArr.length - 2;
        int i4 = e0.i(length, 0, -2);
        if (i4 > length) {
            return null;
        }
        while (!name.equalsIgnoreCase(strArr[length])) {
            if (length == i4) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String d(int i4) {
        return this.f28950a[i4 * 2];
    }

    public final Builder e() {
        Builder builder = new Builder();
        r.Z(builder.f28951a, this.f28950a);
        return builder;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return Arrays.equals(this.f28950a, ((Headers) obj).f28950a);
        }
        return false;
    }

    public final TreeMap f() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        m.e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            String strD = d(i4);
            Locale locale = Locale.US;
            String strC = b.c(locale, "US", strD, locale, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(strC);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(strC, arrayList);
            }
            arrayList.add(g(i4));
        }
        return treeMap;
    }

    public final String g(int i4) {
        return this.f28950a[(i4 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f28950a);
    }

    @Override // java.lang.Iterable
    public final Iterator<g> iterator() {
        int size = size();
        g[] gVarArr = new g[size];
        for (int i4 = 0; i4 < size; i4++) {
            gVarArr[i4] = new g(d(i4), g(i4));
        }
        return m.i(gVarArr);
    }

    public final int size() {
        return this.f28950a.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            String strD = d(i4);
            String strG = g(i4);
            sb2.append(strD);
            sb2.append(": ");
            if (Util.p(strD)) {
                strG = "██";
            }
            sb2.append(strG);
            sb2.append("\n");
        }
        String string = sb2.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
