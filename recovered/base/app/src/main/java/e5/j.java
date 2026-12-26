package e5;

import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f20711e;

    public j(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
        m.f(referenceTable, "referenceTable");
        m.f(onDelete, "onDelete");
        m.f(onUpdate, "onUpdate");
        m.f(columnNames, "columnNames");
        m.f(referenceColumnNames, "referenceColumnNames");
        this.f20707a = referenceTable;
        this.f20708b = onDelete;
        this.f20709c = onUpdate;
        this.f20710d = columnNames;
        this.f20711e = referenceColumnNames;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (m.a(this.f20707a, jVar.f20707a) && m.a(this.f20708b, jVar.f20708b) && m.a(this.f20709c, jVar.f20709c) && m.a(this.f20710d, jVar.f20710d)) {
            return m.a(this.f20711e, jVar.f20711e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20711e.hashCode() + com.google.android.recaptcha.internal.a.e(this.f20710d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f20707a.hashCode() * 31, 31, this.f20708b), 31, this.f20709c), 31);
    }

    public final String toString() {
        return sg.l.H(sg.l.J("\n            |ForeignKey {\n            |   referenceTable = '" + this.f20707a + "',\n            |   onDelete = '" + this.f20708b + "',\n            |   onUpdate = '" + this.f20709c + "',\n            |   columnNames = {" + f9.f.o(wf.m.G0(this.f20710d)) + "\n            |   referenceColumnNames = {" + f9.f.n(wf.m.G0(this.f20711e)) + "\n            |}\n        "));
    }
}
