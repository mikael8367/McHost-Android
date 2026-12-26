package cf;

import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p8 extends cg.c {
    public Iterator C;
    public Iterator D;
    public File E;
    public /* synthetic */ Object F;
    public final /* synthetic */ r8 G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k8 f4574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f4577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedHashSet f4578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f4579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(r8 r8Var, cg.c cVar) {
        super(cVar);
        this.G = r8Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.a(null, null, null, null, this);
    }
}
