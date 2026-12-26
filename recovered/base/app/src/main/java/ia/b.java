package ia;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends z {
    public final /* synthetic */ int C;
    public final /* synthetic */ Object D;

    public /* synthetic */ b(Object obj, int i4) {
        this.C = i4;
        this.D = obj;
    }

    @Override // ia.z
    public final void b() {
        switch (this.C) {
            case 0:
                c cVar = (c) ((androidx.room.o) this.D).f1707b;
                cVar.f23694b.b("unlinkToDeath", new Object[0]);
                cVar.f23705n.asBinder().unlinkToDeath(cVar.f23702k, 0);
                cVar.f23705n = null;
                cVar.f23699g = false;
                return;
            default:
                synchronized (((c) this.D).f23698f) {
                    try {
                        if (((c) this.D).f23703l.get() > 0 && ((c) this.D).f23703l.decrementAndGet() > 0) {
                            ((c) this.D).f23694b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        c cVar2 = (c) this.D;
                        if (cVar2.f23705n != null) {
                            cVar2.f23694b.b("Unbind from service.", new Object[0]);
                            c cVar3 = (c) this.D;
                            cVar3.f23693a.unbindService(cVar3.f23704m);
                            c cVar4 = (c) this.D;
                            cVar4.f23699g = false;
                            cVar4.f23705n = null;
                            cVar4.f23704m = null;
                        }
                        ((c) this.D).e();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
