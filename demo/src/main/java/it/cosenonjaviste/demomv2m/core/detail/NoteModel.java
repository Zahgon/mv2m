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
import android.os.Parcel;
import android.os.Parcelable;
import it.cosenonjaviste.demomv2m.model.Note;
import it.cosenonjaviste.twowaydatabinding.ObservableString;

public class NoteModel implements Parcelable {

    private String noteId;

    private ObservableBoolean error = new ObservableBoolean();

    private ObservableString title = new ObservableString();

    private ObservableString text = new ObservableString();

    private ObservableInt titleError = new ObservableInt();

    private ObservableInt textError = new ObservableInt();

    public NoteModel() {
    }

    protected NoteModel(Parcel in) {
        noteId = in.readString();
        title = in.readParcelable(ObservableString.class.getClassLoader());
        text = in.readParcelable(ObservableString.class.getClassLoader());
        titleError = in.readParcelable(ObservableInt.class.getClassLoader());
        textError = in.readParcelable(ObservableInt.class.getClassLoader());
    }

    public ObservableBoolean getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableString getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableString getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableInt getTitleError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableInt getTextError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(Note note) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int describeContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Creator<NoteModel> CREATOR = new Creator<NoteModel>() {

        @Override
        public NoteModel createFromParcel(Parcel in) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NoteModel[] newArray(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    public boolean isLoaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNoteId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNoteId(String noteId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
