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
import android.content.Intent;

public class ActivityHolder {

    private ViewModelContainer<?> viewModelContainer;

    public void setViewModelContainer(ViewModelContainer<?> viewModelContainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Activity getActivity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startActivity(Intent intent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startActivityForResult(Intent intent, int requestCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finishActivity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finishActivity(ActivityResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <ARG, VM extends ViewModel<ARG, ?>, F extends ViewModelFragment<VM>> F instantiateFragment(Class<F> cls, ARG argument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <ARG, VM extends ViewModel<ARG, ?>, A extends ViewModelActivity<VM>> void startActivity(Class<A> cls, ARG argument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <ARG, VM extends ViewModel<ARG, ?>, A extends ViewModelActivity<VM>> void startActivityForResult(Class<A> cls, int requestCode, ARG argument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
