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
package it.cosenonjaviste.mv2m;

import android.app.Activity;
import android.os.Parcelable;
import android.support.annotation.NonNull;

public abstract class ViewModel<A, M extends Parcelable> {

    public static final String MODEL = "model";

    protected M model;

    protected A argument;

    protected final ActivityHolder activityHolder = new ActivityHolder();

    /**
     * @deprecated Use activityHolder.getActivity() instead.
     */
    @Deprecated
    protected Activity activity;

    public void pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void detachView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected abstract M createModel();

    public void initArgumentAndModel(A arguments, M model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public M initAndResume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public M initAndResume(A arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public M getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public A getArgument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void attachActivity(ViewModelContainer<?> view) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ActivityResult onBackPressed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onResult(int requestCode, ActivityResult activityResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOptionMenuId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean onOptionsItemSelected(int itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
