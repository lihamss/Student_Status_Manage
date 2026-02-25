/**
 * 学籍信息管理 - 前端 API 与公共方法
 */
var StudentApi = (function () {
    var BASE = '/api/students';

    function request(url, options) {
        options = options || {};
        var headers = { 'Content-Type': 'application/json' };
        if (options.headers) {
            for (var k in options.headers) headers[k] = options.headers[k];
        }
        return fetch(url, {
            method: options.method || 'GET',
            headers: headers,
            body: options.body != null ? (typeof options.body === 'string' ? options.body : JSON.stringify(options.body)) : undefined
        }).then(function (res) { return res.json(); });
    }

    return {
        getList: function (params) {
            var q = [];
            if (params.keyword != null) q.push('keyword=' + encodeURIComponent(params.keyword));
            if (params.status != null && params.status !== '') q.push('status=' + encodeURIComponent(params.status));
            if (params.page != null) q.push('page=' + params.page);
            if (params.size != null) q.push('size=' + params.size);
            return request(BASE + (q.length ? '?' + q.join('&') : ''));
        },
        getById: function (id) {
            return request(BASE + '/' + id);
        },
        create: function (data) {
            return request(BASE, { method: 'POST', body: data });
        },
        update: function (id, data) {
            return request(BASE + '/' + id, { method: 'PUT', body: data });
        },
        delete: function (id) {
            return request(BASE + '/' + id, { method: 'DELETE' });
        },
        getStatusOptions: function () {
            return request(BASE + '/status-options');
        }
    };
})();

function escapeHtml(str) {
    if (str == null) return '';
    var s = String(str);
    return s
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;')
        .replace(/'/g, '&#39;');
}
