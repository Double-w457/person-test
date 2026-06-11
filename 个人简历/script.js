// 导航栏链接点击 - 平滑滚动到对应板块
document.querySelectorAll('.nav-menu a').forEach(function (link) {
    link.addEventListener('click', function (e) {
        e.preventDefault();
        var targetId = this.getAttribute('href').substring(1);
        var target = document.getElementById(targetId);
        if (target) {
            target.scrollIntoView({ behavior: 'smooth' });
        }
    });
});

// "联系我" 按钮也做平滑滚动
var contactBtn = document.querySelector('.btn-primary');
if (contactBtn && contactBtn.getAttribute('href') === '#contact') {
    contactBtn.addEventListener('click', function (e) {
        e.preventDefault();
        var target = document.getElementById('contact');
        if (target) {
            target.scrollIntoView({ behavior: 'smooth' });
        }
    });
}

// 联系表单提交
var form = document.getElementById('contactForm');
form.addEventListener('submit', function (e) {
    e.preventDefault();

    var name = document.getElementById('name').value.trim();
    var email = document.getElementById('email').value.trim();
    var message = document.getElementById('message').value.trim();

    if (!name || !email || !message) {
        alert('请填写所有字段后再提交。');
        return;
    }

    // 简单邮箱校验
    if (email.indexOf('@') === -1) {
        alert('请输入有效的邮箱地址。');
        return;
    }

    alert('感谢 ' + name + ' 的留言！我会尽快回复您。');
    form.reset();
});

// 滚动时高亮当前板块对应的导航链接
var sections = document.querySelectorAll('.section, .hero');
var navLinks = document.querySelectorAll('.nav-menu a');

window.addEventListener('scroll', function () {
    var current = '';

    sections.forEach(function (section) {
        var top = section.offsetTop - 80;
        if (window.scrollY >= top) {
            current = section.getAttribute('id') || '';
        }
    });

    navLinks.forEach(function (link) {
        link.style.fontWeight = 'normal';
        var href = link.getAttribute('href');
        if (href === '#' + current) {
            link.style.fontWeight = 'bold';
        }
    });
});
