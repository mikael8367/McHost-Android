package cf;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class mg extends cg.c {
    public final /* synthetic */ d C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f4345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public pi f4346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f4347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f4348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4349f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg(d dVar, cg.c cVar) {
        super(cVar);
        this.C = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4349f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.Y(null, null, null, null, 0, null, this);
    }
}
