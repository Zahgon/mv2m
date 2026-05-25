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
package it.cosenonjaviste.demomv2m.core.list;

import android.databinding.ObservableBoolean;
import android.support.annotation.NonNull;
import java.util.List;
import java.util.concurrent.Executor;
import it.cosenonjaviste.demomv2m.R;
import it.cosenonjaviste.demomv2m.core.Navigator;
import it.cosenonjaviste.demomv2m.model.Note;
import it.cosenonjaviste.demomv2m.model.NoteLoader;
import it.cosenonjaviste.mv2m.ActivityResult;
import it.cosenonjaviste.mv2m.ViewModel;

public class NoteListViewModel extends ViewModel<Void, NoteListModel> {

    private NoteLoader service;

    private ObservableBoolean loading = new ObservableBoolean();

    private final Executor backgroundExecutor;

    private final Executor uiExecutor;

    private Navigator navigator;

    public NoteListViewModel(NoteLoader service, Executor backgroundExecutor, Executor uiExecutor, Navigator navigator) {
        this.service = service;
        this.backgroundExecutor = backgroundExecutor;
        this.uiExecutor = uiExecutor;
        this.navigator = navigator;
    }

    @NonNull
    @Override
    public NoteListModel createModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reloadData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableBoolean getLoading() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void openDetail(String objectId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void openCreateNewNote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onResult(int requestCode, ActivityResult activityResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getOptionMenuId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean onOptionsItemSelected(int itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
