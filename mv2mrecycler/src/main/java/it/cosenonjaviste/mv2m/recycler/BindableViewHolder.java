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
package it.cosenonjaviste.mv2m.recycler;

import android.databinding.ViewDataBinding;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class BindableViewHolder<T> extends RecyclerView.ViewHolder {

    public BindableViewHolder(View itemView) {
        super(itemView);
    }

    public static <B extends ViewDataBinding, T> BindableViewHolder<T> create(B binding, Binder<B, T> binder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <B extends ViewDataBinding, T> BindableViewHolder<T> create(B binding, int variableId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static <T> BindableAdapter.ViewHolderFactory<T> factory(final LayoutInflater layoutInflater, final int variableId, final BindingInflater bindingInflater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void bind(T item);

    public interface Binder<B extends ViewDataBinding, T> {

        void bind(B binding, T item);
    }

    public interface BindingInflater {

        ViewDataBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean attachToRoot);
    }
}
