package ga;

import androidx.room.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22179c;

    public /* synthetic */ g(Object obj, int i4) {
        this.f22178b = i4;
        this.f22179c = obj;
    }

    @Override // ga.e
    public final void a() {
        switch (this.f22178b) {
            case 0:
                synchronized (((h) this.f22179c).f22186f) {
                    try {
                        if (((h) this.f22179c).f22190k.get() > 0 && ((h) this.f22179c).f22190k.decrementAndGet() > 0) {
                            ((h) this.f22179c).f22182b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        h hVar = (h) this.f22179c;
                        if (hVar.f22192m != null) {
                            hVar.f22182b.c("Unbind from service.", new Object[0]);
                            h hVar2 = (h) this.f22179c;
                            hVar2.f22181a.unbindService(hVar2.f22191l);
                            h hVar3 = (h) this.f22179c;
                            hVar3.f22187g = false;
                            hVar3.f22192m = null;
                            hVar3.f22191l = null;
                        }
                        ((h) this.f22179c).c();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                h hVar4 = (h) ((o) this.f22179c).f1707b;
                hVar4.f22182b.c("unlinkToDeath", new Object[0]);
                ((b) hVar4.f22192m).f22172a.unlinkToDeath(hVar4.j, 0);
                hVar4.f22192m = null;
                hVar4.f22187g = false;
                return;
        }
    }
}
