/**
 * SimpleSortable - 轻量级拖拽排序组件
 * 基于HTML5 Drag and Drop API，兼容IE11+
 */
(function(window) {
    'use strict';

    function SimpleSortable(options) {
        this.container = typeof options.el === 'string'
            ? document.querySelector(options.el)
            : options.el;
        this.handle = options.handle || null;
        this.onSort = options.onSort || function() {};
        this.dragItem = null;
        this.dragIndex = -1;

        if (!this.container) return;
        this._init();
    }

    SimpleSortable.prototype._init = function() {
        var self = this;
        var items = this._getItems();

        for (var i = 0; i < items.length; i++) {
            this._bindItem(items[i]);
        }
    };

    SimpleSortable.prototype._getItems = function() {
        var children = this.container.children;
        var items = [];
        for (var i = 0; i < children.length; i++) {
            if (children[i].nodeType === 1) {
                items.push(children[i]);
            }
        }
        return items;
    };

    SimpleSortable.prototype._bindItem = function(item) {
        var self = this;
        item.setAttribute('draggable', 'true');

        item.addEventListener('dragstart', function(e) {
            self.dragItem = this;
            self.dragIndex = self._getIndex(this);
            this.style.opacity = '0.5';
            e.dataTransfer.effectAllowed = 'move';
            e.dataTransfer.setData('text/plain', '');
        });

        item.addEventListener('dragend', function(e) {
            this.style.opacity = '1';
            self.dragItem = null;
            // 移除所有拖拽样式
            var items = self._getItems();
            for (var i = 0; i < items.length; i++) {
                items[i].className = items[i].className.replace(/\s*sortable-drag-over/g, '');
            }
            self.onSort(self.toArray());
        });

        item.addEventListener('dragover', function(e) {
            e.preventDefault();
            e.dataTransfer.dropEffect = 'move';
            if (self.dragItem && self.dragItem !== this) {
                this.className += ' sortable-drag-over';
            }
        });

        item.addEventListener('dragleave', function(e) {
            this.className = this.className.replace(/\s*sortable-drag-over/g, '');
        });

        item.addEventListener('drop', function(e) {
            e.preventDefault();
            e.stopPropagation();
            this.className = this.className.replace(/\s*sortable-drag-over/g, '');
            if (self.dragItem && self.dragItem !== this) {
                var items = self._getItems();
                var dropIndex = self._getIndex(this);
                if (self.dragIndex < dropIndex) {
                    self.container.insertBefore(self.dragItem, this.nextSibling);
                } else {
                    self.container.insertBefore(self.dragItem, this);
                }
            }
        });
    };

    SimpleSortable.prototype._getIndex = function(el) {
        var items = this._getItems();
        for (var i = 0; i < items.length; i++) {
            if (items[i] === el) return i;
        }
        return -1;
    };

    SimpleSortable.prototype.toArray = function() {
        var items = this._getItems();
        var result = [];
        for (var i = 0; i < items.length; i++) {
            result.push(items[i].getAttribute('data-id') || items[i].getAttribute('data-index') || i);
        }
        return result;
    };

    SimpleSortable.prototype.refresh = function() {
        var items = this._getItems();
        for (var i = 0; i < items.length; i++) {
            if (!items[i].getAttribute('draggable')) {
                this._bindItem(items[i]);
            }
        }
    };

    window.SimpleSortable = SimpleSortable;
})(window);
