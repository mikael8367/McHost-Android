package mi;

import cf.ii;
import java.util.ArrayList;
import java.util.List;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends ii {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f28190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f28191g;

    public b(b0 b0Var, int i4) {
        m mVar;
        this.f28189e = i4;
        switch (i4) {
            case 1:
                this.f28191g = new ArrayList();
                this.f28190f = b0Var;
                break;
            case 2:
                this.f28191g = new StringBuilder();
                this.f28190f = b0Var;
                break;
            default:
                this.f28190f = b0Var;
                b0 b0Var2 = b0.f28192b;
                if (b0Var.ordinal() > 1) {
                    mVar = new m(false);
                } else {
                    k kVar = new k(false);
                    kVar.f28215c = null;
                    mVar = kVar;
                }
                this.f28191g = mVar;
                break;
        }
    }

    public static char[] k0(String str, ni.b bVar) {
        try {
            char[] chars = Character.toChars(Integer.parseInt(str, 16));
            if (chars.length == 1 && Character.isSurrogate(chars[0])) {
                throw new IllegalArgumentException();
            }
            return chars;
        } catch (IllegalArgumentException unused) {
            throw new w("Invalid unicode escape sequence", new x(bVar, 0));
        }
    }

    @Override // cf.ii
    public Object D(ni.b bVar) {
        switch (this.f28189e) {
            case 2:
                StringBuilder sb2 = (StringBuilder) this.f28191g;
                String text = bVar.getText();
                if (!text.isEmpty()) {
                    if (text.length() == 1) {
                        sb2.append('\\');
                    } else {
                        char cCharAt = text.charAt(1);
                        if (cCharAt == '\"') {
                            sb2.append('\"');
                        } else if (cCharAt == '\'') {
                            sb2.append('\'');
                        } else if (cCharAt == 'U') {
                            sb2.append(k0(text.substring(2), bVar));
                        } else if (cCharAt == '\\') {
                            sb2.append('\\');
                        } else if (cCharAt == 'b') {
                            sb2.append('\b');
                        } else if (cCharAt == 'f') {
                            sb2.append('\f');
                        } else if (cCharAt == 'n') {
                            sb2.append('\n');
                        } else if (cCharAt == 'r') {
                            sb2.append('\r');
                        } else if (cCharAt == 't') {
                            sb2.append('\t');
                        } else {
                            if (cCharAt != 'u') {
                                throw new w(f0.o("Invalid escape sequence '", text, "'"), new x(bVar, 0));
                            }
                            sb2.append(k0(text.substring(2), bVar));
                        }
                    }
                }
                return sb2;
            default:
                return super.D(bVar);
        }
    }

    @Override // cf.ii
    public Object K(ni.b bVar) {
        switch (this.f28189e) {
            case 2:
                return j0(bVar.getText(), bVar);
            default:
                return super.K(bVar);
        }
    }

    @Override // cf.ii
    public Object Q(ni.g gVar) {
        switch (this.f28189e) {
            case 2:
                return j0(gVar.getText(), gVar);
            default:
                return super.Q(gVar);
        }
    }

    @Override // cf.ii
    public Object R(ni.g gVar) {
        switch (this.f28189e) {
            case 2:
                return j0(gVar.getText(), gVar);
            default:
                return super.R(gVar);
        }
    }

    @Override // cf.ii
    public Object V(ni.g gVar) {
        switch (this.f28189e) {
            case 1:
                StringBuilder sb2 = (StringBuilder) new b(this.f28190f, 2).V(gVar);
                ArrayList arrayList = (ArrayList) this.f28191g;
                arrayList.add(sb2.toString());
                return arrayList;
            default:
                return super.V(gVar);
        }
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        switch (this.f28189e) {
            case 0:
                m mVar = (m) obj2;
                if (((m) obj) == null) {
                    return null;
                }
                return mVar;
            case 1:
                List list = (List) obj2;
                if (((List) obj) == null) {
                    return null;
                }
                return list;
            default:
                StringBuilder sb2 = (StringBuilder) obj2;
                if (((StringBuilder) obj) == null) {
                    return null;
                }
                return sb2;
        }
    }

    @Override // cf.ii
    public Object e0(ni.g gVar) {
        switch (this.f28189e) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f28191g;
                arrayList.add(gVar.getText());
                return arrayList;
            default:
                return super.e0(gVar);
        }
    }

    @Override // cf.ii
    public final Object i() {
        switch (this.f28189e) {
            case 0:
                return (m) this.f28191g;
            case 1:
                return (ArrayList) this.f28191g;
            default:
                return (StringBuilder) this.f28191g;
        }
    }

    public StringBuilder j0(String str, rh.m mVar) {
        b0 b0Var = b0.f28192b;
        if (this.f28190f.ordinal() <= 1 && str.indexOf(9) != -1) {
            throw new w("Use \\t to represent a tab in a string (TOML versions before 1.0.0)", new x(mVar, 0));
        }
        StringBuilder sb2 = (StringBuilder) this.f28191g;
        sb2.append(str);
        return sb2;
    }

    @Override // cf.ii
    public Object w(ni.b bVar) {
        Object objZ;
        switch (this.f28189e) {
            case 0:
                m mVar = (m) this.f28191g;
                ni.j jVar = (ni.j) bVar.c(ni.j.class);
                if (jVar != null && (objZ = new c0(this.f28190f).z(jVar)) != null) {
                    x xVar = new x(bVar, 0);
                    try {
                        mVar.b(objZ, xVar);
                    } catch (v e10) {
                        throw new w(e10.getMessage(), xVar);
                    }
                    break;
                }
                return mVar;
            default:
                return super.w(bVar);
        }
    }

    @Override // cf.ii
    public Object x(ni.b bVar) {
        switch (this.f28189e) {
            case 2:
                return j0(bVar.getText(), bVar);
            default:
                return super.x(bVar);
        }
    }
}
