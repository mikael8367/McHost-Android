package y4;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import cf.hj;
import cf.n5;
import com.google.android.gms.ads.MobileAds;
import i3.i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TopicsManager f36497a;

    public g(TopicsManager mTopicsManager) {
        m.f(mTopicsManager, "mTopicsManager");
        this.f36497a = mTopicsManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(g gVar, b bVar, ag.c cVar) {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i4 = fVar.f36496d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fVar.f36496d = i4 - Integer.MIN_VALUE;
            } else {
                fVar = new f(gVar, cVar);
            }
        } else {
            fVar = new f(gVar, cVar);
        }
        Object objR = fVar.f36494b;
        bg.a aVar = bg.a.f2840a;
        int i10 = fVar.f36496d;
        if (i10 == 0) {
            n5.y(objR);
            GetTopicsRequest getTopicsRequestA = gVar.a(bVar);
            fVar.f36493a = gVar;
            fVar.f36496d = 1;
            ug.m mVar = new ug.m(1, hj.l(fVar));
            mVar.s();
            gVar.f36497a.getTopics(getTopicsRequestA, new i3.d(0), new a3.d(mVar));
            objR = mVar.r();
            if (objR == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = fVar.f36493a;
            n5.y(objR);
        }
        return gVar.b(i.i(objR));
    }

    public GetTopicsRequest a(b request) {
        m.f(request, "request");
        GetTopicsRequest getTopicsRequestBuild = i.e().setAdsSdkName(MobileAds.ERROR_DOMAIN).build();
        m.e(getTopicsRequestBuild, "Builder()\n            .s…ame)\n            .build()");
        return getTopicsRequestBuild;
    }

    public c b(GetTopicsResponse response) {
        m.f(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicJ = i.j(it.next());
            arrayList.add(new d(topicJ.getTopicId(), topicJ.getTaxonomyVersion(), topicJ.getModelVersion()));
        }
        return new c(arrayList);
    }

    public Object c(b bVar, ag.c cVar) {
        return d(this, bVar, cVar);
    }
}
