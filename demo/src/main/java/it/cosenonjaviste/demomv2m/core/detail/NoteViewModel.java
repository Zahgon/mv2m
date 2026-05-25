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
package it.cosenonjaviste.demomv2m.core.detail;

import android.databinding.ObservableBoolean;
import android.databinding.ObservableInt;
import android.support.annotation.NonNull;
import java.util.concurrent.Executor;
import it.cosenonjaviste.demomv2m.R;
import it.cosenonjaviste.demomv2m.core.MessageManager;
import it.cosenonjaviste.demomv2m.model.Note;
import it.cosenonjaviste.demomv2m.model.NoteLoader;
import it.cosenonjaviste.demomv2m.model.NoteSaver;
import it.cosenonjaviste.mv2m.ActivityResult;
import it.cosenonjaviste.mv2m.ViewModel;
import it.cosenonjaviste.twowaydatabinding.ObservableString;
import retrofit.RetrofitError;

public class NoteViewModel extends ViewModel<String, NoteModel> {

    private final Executor backgroundExecutor;

    private final Executor uiExecutor;

    private NoteLoader noteLoader;

    private NoteSaver noteSaver;

    private MessageManager messageManager;

    public final ObservableBoolean loading = new ObservableBoolean();

    public final ObservableBoolean sending = new ObservableBoolean();

    public NoteViewModel(Executor backgroundExecutor, Executor uiExecutor, NoteLoader noteLoader, NoteSaver noteSaver, MessageManager messageManager) {
        this.backgroundExecutor = backgroundExecutor;
        this.uiExecutor = uiExecutor;
        this.noteLoader = noteLoader;
        this.noteSaver = noteSaver;
        this.messageManager = messageManager;
    }

    @NonNull
    @Override
    public NoteModel createModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reloadData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void executeServerCall() {
        try {
            final Note note = noteLoader.load(getArgument());
            uiExecutor.execute(new Runnable() {

                @Override
                public void run() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        } catch (Exception e) {
            uiExecutor.execute(new Runnable() {

                @Override
                public void run() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        }
    }

    public void save() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void hideSendProgressAndShoMessage(final int message) {
        uiExecutor.execute(new Runnable() {

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private boolean checkMandatory(ObservableString bindableString, ObservableInt error) {
        boolean empty = bindableString.isEmpty();
        error.set(empty ? R.string.mandatory_field : 0);
        return !empty;
    }

    @Override
    public ActivityResult onBackPressed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
