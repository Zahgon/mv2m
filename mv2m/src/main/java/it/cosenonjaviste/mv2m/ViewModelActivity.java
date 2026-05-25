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
import android.support.v7.app.AppCompatActivity;
import android.view.Menu;
import android.view.MenuItem;

public abstract class ViewModelActivity<VM extends ViewModel<?, ?>> extends AppCompatActivity implements ViewModelContainer<VM> {

    private ViewModelManager<VM> vmManager;

    protected VM viewModel;

    @Override
    protected void onCreate(Bundle state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFragmentTag(Object args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onResume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onPause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onDestroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onBackPressed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Activity getActivity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
