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
package it.cosenonjaviste.demomv2m.model;

import android.os.Parcel;
import android.os.Parcelable;

public class Note implements Parcelable {

    private String objectId;

    private String title;

    private String text;

    Note() {
    }

    public Note(String objectId, String title) {
        this.objectId = objectId;
        this.title = title;
    }

    public Note(String objectId, String title, String text) {
        this.objectId = objectId;
        this.title = title;
        this.text = text;
    }

    protected Note(Parcel in) {
        objectId = in.readString();
        title = in.readString();
        text = in.readString();
    }

    public String getObjectId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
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

    public static final Creator<Note> CREATOR = new Creator<Note>() {

        @Override
        public Note createFromParcel(Parcel in) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Note[] newArray(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };
}
