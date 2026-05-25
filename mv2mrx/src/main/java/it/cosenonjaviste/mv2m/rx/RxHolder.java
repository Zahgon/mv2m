/*
 *  Copyright 2015 Fabio Collini.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package it.cosenonjaviste.mv2m.rx;

import java.util.ArrayList;
import java.util.List;
import rx.Observable;
import rx.Observer;
import rx.functions.Action0;
import rx.functions.Action1;
import rx.observables.ConnectableObservable;
import rx.subscriptions.CompositeSubscription;

public class RxHolder {

    private SchedulerManager schedulerManager;

    private final CompositeSubscription connectableSubscriptions = new CompositeSubscription();

    private CompositeSubscription subscriptions = new CompositeSubscription();

    protected final List<ObservableWithObserver> observables = new ArrayList<>();

    public RxHolder(SchedulerManager schedulerManager) {
        this.schedulerManager = schedulerManager;
    }

    public <T> void subscribe(final Action1<Boolean> loadingAction, Observable<T> observable, Action1<? super T> onNext, Action1<Throwable> onError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> void subscribe(Observable<T> observable, Action1<? super T> onNext, Action1<Throwable> onError) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> void subscribe(Observable<T> observable, final Action1<? super T> onNext, final Action1<Throwable> onError, final Action0 onCompleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> void subscribe(final Action1<Boolean> loadingAction, Observable<T> observable, final Action1<? super T> onNext, final Action1<Throwable> onError, final Action0 onCompleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> void subscribe(final ObservableWithObserver<T> observableWithObserver) {
        subscriptions.add(observableWithObserver.observable.subscribe(observableWithObserver.observer));
    }

    public void resubscribePendingObservable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompositeSubscription getSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ObservableWithObserver<T> {

        public final ConnectableObservable<T> observable;

        public Observer<T> observer;

        public ObservableWithObserver(ConnectableObservable<T> observable) {
            this.observable = observable;
        }
    }
}
