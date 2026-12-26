package hj;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f23477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bj.a f23478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bj.a f23479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f23480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f23482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f23483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f23484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23485i;

    public d(i iVar, bj.a aVar, bj.a aVar2) {
        if (iVar == null) {
            throw new NullPointerException("tag in a Node is required.");
        }
        this.f23477a = iVar;
        this.f23478b = aVar;
        this.f23479c = aVar2;
        this.f23480d = Object.class;
        this.f23481e = false;
        this.f23485i = true;
    }

    public abstract e a();
}
