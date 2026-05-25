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
package it.cosenonjaviste.demomv2m.ui;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import it.cosenonjaviste.demomv2m.BuildConfig;
import it.cosenonjaviste.demomv2m.core.Navigator;
import it.cosenonjaviste.demomv2m.model.NoteLoader;
import it.cosenonjaviste.demomv2m.model.NoteSaver;
import retrofit.RequestInterceptor;
import retrofit.RestAdapter;

public class ObjectFactory {

    protected Navigator navigator;

    protected NoteLoader noteLoader;

    protected NoteSaver noteSaver;

    protected Executor backgroundExecutor;

    protected Executor uiExecutor;

    private static ObjectFactory singleton;

    public static ObjectFactory singleton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static void setSingleton(ObjectFactory singleton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Navigator navigator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NoteSaver noteSaverService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NoteLoader noteLoaderService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> T createService(Class<T> serviceClass) {
        //    curl -X GET \
        //            -H "Content-Type: application/json" \
        //    https://api.parse.com/1/classes/Note
        RestAdapter restAdapter = new RestAdapter.Builder().setRequestInterceptor(new RequestInterceptor() {

            @Override
            public void intercept(RequestFacade request) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }).setEndpoint("https://api.parse.com/1/classes/").build();
        if (BuildConfig.DEBUG) {
            restAdapter.setLogLevel(RestAdapter.LogLevel.FULL);
        }
        return restAdapter.create(serviceClass);
    }

    @NonNull
    public Executor backgroundExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Executor uiExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
