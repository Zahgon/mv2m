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
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v7.app.AppCompatActivity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

class ViewModelManager<VM extends ViewModel<?, ?>> {

    public static final String RESULT_DATA = "RESULT_DATA";

    private VM viewModel;

    public <A extends AppCompatActivity & ViewModelContainer<VM>> VM getOrCreate(A activity, Bundle state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <F extends Fragment & ViewModelContainer<VM>> VM getOrCreate(F fragment, Bundle state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private VM getOrCreate(final ViewModelContainer<VM> container, FragmentManager fragmentManager, Bundle state, Bundle arguments) {
        Object args = null;
        if (arguments != null) {
            args = ArgumentManager.readArgument(arguments);
        }
        ViewModelRetainedFragment<VM> retainedFragment = ViewModelRetainedFragment.getOrCreateFragment(fragmentManager, ViewModelRetainedFragment.TAG + container.getFragmentTag(args));
        viewModel = retainedFragment.viewModel;
        if (viewModel == null) {
            viewModel = container.createViewModel();
            retainedFragment.viewModel = viewModel;
            Parcelable model = null;
            if (state != null) {
                model = state.getParcelable(ViewModel.MODEL);
            }
            ((ViewModel) viewModel).initArgumentAndModel(args, model);
        }
        viewModel.attachActivity(container);
        return viewModel;
    }

    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void saveState(final Bundle outState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onBackPressed(Activity activity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
