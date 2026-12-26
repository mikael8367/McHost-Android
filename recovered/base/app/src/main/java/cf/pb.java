package cf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class pb extends cg.c {
    public Map C;
    public Map D;
    public Iterator E;
    public Object F;
    public Iterable G;
    public /* synthetic */ Object H;
    public final /* synthetic */ d I;
    public int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.e f4591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.e f4592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f4593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f4594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f4595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ob f4596f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(d dVar, cg.c cVar) {
        super(cVar);
        this.I = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.H = obj;
        this.J |= Integer.MIN_VALUE;
        return this.I.U(null, null, null, this);
    }
}
