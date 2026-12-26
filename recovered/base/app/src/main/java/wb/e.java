package wb;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import ub.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ub.e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34878a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f34879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f34880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f34881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ub.d f34882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34883f;

    public e(Writer writer, HashMap map, HashMap map2, a aVar, boolean z2) {
        this.f34879b = new JsonWriter(writer);
        this.f34880c = map;
        this.f34881d = map2;
        this.f34882e = aVar;
        this.f34883f = z2;
    }

    @Override // ub.e
    public final ub.e a(ub.c cVar, boolean z2) throws IOException {
        String str = cVar.f33388a;
        j();
        JsonWriter jsonWriter = this.f34879b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z2);
        return this;
    }

    @Override // ub.e
    public final ub.e b(ub.c cVar, double d10) throws IOException {
        String str = cVar.f33388a;
        j();
        JsonWriter jsonWriter = this.f34879b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d10);
        return this;
    }

    @Override // ub.e
    public final ub.e c(ub.c cVar, long j) throws IOException {
        String str = cVar.f33388a;
        j();
        JsonWriter jsonWriter = this.f34879b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j);
        return this;
    }

    @Override // ub.e
    public final ub.e d(ub.c cVar, int i4) throws IOException {
        String str = cVar.f33388a;
        j();
        JsonWriter jsonWriter = this.f34879b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(i4);
        return this;
    }

    @Override // ub.e
    public final ub.e e(ub.c cVar, Object obj) throws IOException {
        i(obj, cVar.f33388a);
        return this;
    }

    @Override // ub.g
    public final g f(String str) throws IOException {
        j();
        this.f34879b.value(str);
        return this;
    }

    @Override // ub.g
    public final g g(boolean z2) throws IOException {
        j();
        this.f34879b.value(z2);
        return this;
    }

    public final e h(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f34879b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i(entry.getValue(), (String) key);
                    } catch (ClassCastException e10) {
                        throw new ub.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            ub.d dVar = (ub.d) this.f34880c.get(obj.getClass());
            if (dVar != null) {
                jsonWriter.beginObject();
                dVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            ub.f fVar = (ub.f) this.f34881d.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f34882e.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            if (obj instanceof f) {
                int number = ((f) obj).getNumber();
                j();
                jsonWriter.value(number);
                return this;
            }
            String strName = ((Enum) obj).name();
            j();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            j();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i4 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i4 < length) {
                jsonWriter.value(iArr[i4]);
                i4++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i4 < length2) {
                long j = jArr[i4];
                j();
                jsonWriter.value(j);
                i4++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i4 < length3) {
                jsonWriter.value(dArr[i4]);
                i4++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i4 < length4) {
                jsonWriter.value(zArr[i4]);
                i4++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i4 < length5) {
                h(numberArr[i4]);
                i4++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i4 < length6) {
                h(objArr[i4]);
                i4++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e i(Object obj, String str) throws IOException {
        boolean z2 = this.f34883f;
        JsonWriter jsonWriter = this.f34879b;
        if (z2) {
            if (obj == null) {
                return this;
            }
            j();
            jsonWriter.name(str);
            h(obj);
            return this;
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        h(obj);
        return this;
    }

    public final void j() {
        if (!this.f34878a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
