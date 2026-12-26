package q9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends j implements NavigableMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f30423f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient v f30424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient i f30425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient n f30426e;

    static {
        v vVarK = o.k(r.f30435b);
        f fVar = i.f30407b;
        f30423f = new n(vVarK, t.f30439e, null);
    }

    public n(v vVar, i iVar, n nVar) {
        this.f30424c = vVar;
        this.f30425d = iVar;
        this.f30426e = nVar;
    }

    public static n c(TreeMap treeMap) {
        r rVar = r.f30435b;
        Comparator comparator = treeMap.comparator();
        int i4 = 1;
        boolean zEquals = comparator == null ? true : rVar.equals(comparator);
        Collection collectionEntrySet = treeMap.entrySet();
        if (!(collectionEntrySet instanceof Collection)) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr = (Map.Entry[]) collectionEntrySet.toArray(j.f30410b);
        int length = entryArr.length;
        if (length == 0) {
            return d(rVar);
        }
        int i10 = 0;
        if (length == 1) {
            Map.Entry entry = entryArr[0];
            Objects.requireNonNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object[] objArr = {key};
            for (int i11 = 0; i11 < 1; i11++) {
                if (objArr[i11] == null) {
                    throw new NullPointerException(l.c.e(i11, "at index "));
                }
            }
            v vVar = new v(i.i(objArr, 1), rVar);
            Object[] objArr2 = {value};
            while (i10 < 1) {
                if (objArr2[i10] == null) {
                    throw new NullPointerException(l.c.e(i10, "at index "));
                }
                i10++;
            }
            return new n(vVar, i.i(objArr2, 1), null);
        }
        Object[] objArr3 = new Object[length];
        Object[] objArr4 = new Object[length];
        if (zEquals) {
            while (i10 < length) {
                Map.Entry entry2 = entryArr[i10];
                Objects.requireNonNull(entry2);
                Object key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                a.f(key2, value2);
                objArr3[i10] = key2;
                objArr4[i10] = value2;
                i10++;
            }
        } else {
            Arrays.sort(entryArr, 0, length, new a2.f(8));
            Map.Entry entry3 = entryArr[0];
            Objects.requireNonNull(entry3);
            Object key3 = entry3.getKey();
            objArr3[0] = key3;
            Object value3 = entry3.getValue();
            objArr4[0] = value3;
            a.f(objArr3[0], value3);
            while (i4 < length) {
                Map.Entry entry4 = entryArr[i4 - 1];
                Objects.requireNonNull(entry4);
                Map.Entry entry5 = entryArr[i4];
                Objects.requireNonNull(entry5);
                Object key4 = entry5.getKey();
                Object value4 = entry5.getValue();
                a.f(key4, value4);
                objArr3[i4] = key4;
                objArr4[i4] = value4;
                if (rVar.compare(key3, key4) == 0) {
                    throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.l("Multiple entries with same key: ", String.valueOf(entry4), " and ", String.valueOf(entry5)));
                }
                i4++;
                key3 = key4;
            }
        }
        return new n(new v(i.i(objArr3, length), rVar), i.i(objArr4, length), null);
    }

    public static n d(Comparator comparator) {
        if (r.f30435b.equals(comparator)) {
            return f30423f;
        }
        v vVarK = o.k(comparator);
        f fVar = i.f30407b;
        return new n(vVarK, t.f30439e, null);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        Map.Entry entryCeilingEntry = ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return entryCeilingEntry.getKey();
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f30424c.f30428d;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.f30424c.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        n nVar = this.f30426e;
        if (nVar != null) {
            return nVar;
        }
        boolean zIsEmpty = isEmpty();
        v vVar = this.f30424c;
        if (!zIsEmpty) {
            return new n((v) vVar.descendingSet(), this.f30425d.g(), this);
        }
        Comparator comparator = vVar.f30428d;
        return d((comparator instanceof s ? (s) comparator : new d(comparator)).a());
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final n headMap(Object obj, boolean z2) {
        obj.getClass();
        return h(0, this.f30424c.l(obj, z2));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final n subMap(Object obj, boolean z2, Object obj2, boolean z8) {
        obj.getClass();
        obj2.getClass();
        if (this.f30424c.f30428d.compare(obj, obj2) <= 0) {
            return headMap(obj2, z8).tailMap(obj, z2);
        }
        throw new IllegalArgumentException(a.c("expected fromKey <= toKey but %s > %s", obj, obj2));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().g().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f30424c.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        Map.Entry entryFloorEntry = floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getKey();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final n tailMap(Object obj, boolean z2) {
        obj.getClass();
        return h(this.f30424c.m(obj, z2), this.f30425d.size());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // q9.j, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        v vVar = this.f30424c;
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(vVar.f30447f, obj, vVar.f30428d);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.f30425d.get(iBinarySearch);
    }

    public final n h(int i4, int i10) {
        i iVar = this.f30425d;
        if (i4 == 0) {
            if (i10 == iVar.size()) {
                return this;
            }
            i4 = 0;
        }
        v vVar = this.f30424c;
        return i4 == i10 ? d(vVar.f30428d) : new n(vVar.n(i4, i10), iVar.subList(i4, i10), null);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        Map.Entry entryHigherEntry = higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return entryHigherEntry.getKey();
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Set keySet() {
        return this.f30424c;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().g().get(this.f30425d.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f30424c.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        Map.Entry entryLowerEntry = lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return entryLowerEntry.getKey();
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.f30424c;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f30425d.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Collection values() {
        return this.f30425d;
    }
}
