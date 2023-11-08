(async() => {
    await fetch("https://app.schoology.com/login?destination=course%2F6828488200%2Fmaterials", {
        "headers": {
            "accept": "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8",
            "accept-language": "en-US,en;q=0.9",
            "cache-control": "max-age=0",
            "content-type": "application/x-www-form-urlencoded",
            "sec-ch-ua": "\"Brave\";v=\"119\", \"Chromium\";v=\"119\", \"Not?A_Brand\";v=\"24\"",
            "sec-ch-ua-mobile": "?0",
            "sec-ch-ua-platform": "\"Windows\"",
            "sec-fetch-dest": "document",
            "sec-fetch-mode": "navigate",
            "sec-fetch-site": "same-origin",
            "sec-fetch-user": "?1",
            "sec-gpc": "1",
            "upgrade-insecure-requests": "1"
        },
        "referrer": "https://app.schoology.com/login?destination=course%2F6828488200%2Fmaterials",
        "referrerPolicy": "strict-origin-when-cross-origin",
        "body": "mail=unal4623%40students.d211.org&pass=000499871&school=&school_nid=&form_build_id=a687c53-LgXlVvYHvybnCJZzjF8NnLoSedq61hyqaSeo13UExuM&form_id=s_user_login_form",
        "method": "POST",
        "mode": "cors",
        "credentials": "include"
    });
window.location.reload();
})();