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

import android.databinding.ObservableArrayList;
import android.databinding.ObservableBoolean;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import it.cosenonjaviste.demomv2m.model.Note;

public class NoteListModel implements Parcelable {

    private ObservableArrayList<Note> items = new ObservableArrayList<>();

    private ObservableBoolean error = new ObservableBoolean();

    private boolean loaded;

    public NoteListModel() {
    }

    protected NoteListModel(Parcel in) {
        error = in.readParcelable(ObservableBoolean.class.getClassLoader());
        in.readList(items, getClass().getClassLoader());
        loaded = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int describeContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Creator<NoteListModel> CREATOR = new Creator<NoteListModel>() {

        @Override
        public NoteListModel createFromParcel(Parcel in) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NoteListModel[] newArray(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    public ObservableArrayList<Note> getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservableBoolean getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadedData(List<Note> notes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadedWithError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateItem(Note newNote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
