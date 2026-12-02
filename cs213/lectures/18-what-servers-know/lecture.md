---
marp: true
theme: lecture
paginate: true
---

<style>
.caption { font-size: 20px; color: var(--secondary); }
.small-table table { font-size: 0.8em; }
/* The request on "More Than an Address" has one long header line. */
.small-code pre { font-size: 0.7em; }
/* IEEE reference list on the last slides. */
.references { font-size: 0.7em; }
</style>

# What the Server Knows About You

Colan Biemer

---

## Free

Facebook and Instagram cost nothing to use. In 2025, Meta, the company that owns them, made $201 billion. $196 billion of it, 97.6%, came from ads [[1]](#37).

What are advertisers paying for?

---

# One Request

---

## More Than an Address

<p class="caption">Clicking a Google result for Wikipedia's Cat page</p>

<div class="small-code">

```text
GET /wiki/Cat HTTP/1.1
Host: en.wikipedia.org
User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:145.0) Gecko/20100101 Firefox/145.0
Accept-Language: en-US,en;q=0.5
Referer: https://www.google.com/
Cookie: session=8f3a9c2e
```

</div>

- The first line is the [request](../17-history-of-servers/lecture.html#25): get the page at `/wiki/Cat`.
- Each line after is a **header**: a label the browser adds on its own.

---

## What the Headers Say

<div class="small-table">
<center>

| Header            | Tells the server                                     |
| ----------------- | ---------------------------------------------------- |
| `Host`            | which site you want                                  |
| `User-Agent`      | your browser, its version, and your operating system |
| `Accept-Language` | the languages your browser is set to                 |
| `Referer`         | the site you were on when you clicked                |
| `Cookie`          | what this site handed your browser last time         |

</center>
</div>

Every request also comes from an [IP address](../17-history-of-servers/lecture.html#19), so the response knows where to go. An IP address gives away roughly where you are, often the city.

---

## `Referer`

_Referer_ is misspelled. The word is _referrer_.

The misspelling was in Phillip Hallam-Baker's proposal to add the header to HTTP. By the time HTTP's rules were published in 1996, it was too late to fix [[2]](#37). Every browser still sends it spelled wrong.

JavaScript spells it right: `document.referrer`.

---

## See It Yourself

1. Open DevTools and click **Network**.
2. Reload the page.
3. Click the first row, then **Headers**. **Request Headers** is what your browser sent. (Chrome shows `Host` as `:authority`.)

Each row is one request. Loading one page often sends dozens.

What does the server do with them?

---

## A Line in the Log

A server writes down each request as one line in a **log**. A typical line holds:

<div class="small-table">
<center>

| Piece                                 | Means              |
| ------------------------------------- | ------------------ |
| `203.0.113.7`                         | your IP address    |
| `[28/Nov/2026:15:15:02 -0500]`        | when               |
| `"GET /search?q=running+shoes ..."`   | what you asked for |
| `200`                                 | the status code    |
| `"https://shoes.example/"`            | the `Referer`      |
| `"Mozilla/5.0 (Windows NT 10.0; ..."` | the `User-Agent`   |

</center>
</div>

What you type in a search box goes in the [query string](../13-js-forms-dom/lecture.html#23), so it goes in the log.

---

## 2006: AOL Shares Its Searches

On August 4, 2006, AOL's research team put a file online for researchers: 20 million searches, typed by over 650,000 AOL users over three months [[3]](#37).

Names were swapped for numbers. AOL took the file down by August 7, but by then it had been copied all over the internet [[3]](#37).

Were numbers enough to hide who searched?

---

## User No. 4417749

User No. 4417749's searches ran from "numb fingers" to "dog that urinates on everything" [[4]](#37).

Reporters at _The New York Times_ matched clues in the searches to phone book listings [[3]](#37). Five days after the release, with her permission, they printed her name: Thelma Arnold, a 62-year-old widow in Lilburn, Georgia.

When a reporter read her part of the list, she said: "Those are my searches" [[4]](#37).

---

## Fallout

- AOL apologized and called the release a mistake [[3]](#37).
- On August 21, its chief technology officer, Maureen Govern, resigned. Reports said the researcher who released the file and his boss were fired [[3]](#37).
- In September, AOL users sued [[3]](#37).

---

# Remembering You

---

## HTTP Forgets

Each request stands on its own. The log keeps them all, but nothing in a request says it came from the same person as the last one.

So how does a store know what's in your cart when you go to the next page?

---

## 1994: Cookies

In 1994, Lou Montulli, a programmer at Netscape, was building an online store for MCI, a phone company. MCI didn't want its servers keeping track of half-finished orders, so it asked for the browser to keep them instead [[5]](#37).

His answer was the **cookie**. Netscape's browser supported it in October 1994 [[5]](#37).

Cookies were on by default, and nobody was told. The public learned about them from a _Financial Times_ article in February 1996 [[5]](#37).

---

## How a Cookie Works

<p class="caption">In the response, on the first visit</p>

```text
Set-Cookie: cart=8f3a9c
```

<p class="caption">In every request after that, to the same site</p>

```text
Cookie: cart=8f3a9c
```

The browser saves the cookie and sends it back with every request to that site, like the `Cookie` line in the [Cat request](#4) [[5]](#37). MCI wanted the cart itself in the cookie. Today it usually holds only a label, like `8f3a9c`, and the cart sits in the site's [database](../17-history-of-servers/lecture.html#28), filed under it. Cookies are also how a site keeps you logged in and remembers your settings.

---

## `document.cookie`

```js
document.cookie = "theme=dark";
console.log(document.cookie); // theme=dark
```

JavaScript can set cookies too. On a site that already has cookies, `document.cookie` lists those as well, at least the ones the site lets JavaScript read. Try it in the Console of any site.

---

# Followed Around

---

## Other Servers on the Page

A cookie goes back only to the server that set it. But a page can load images, scripts, and fonts from other companies' servers, as your pages did with [Bootstrap from a CDN](../07-css-bootstrap/lecture.html#21).

Each one is its own request, with its own headers and cookies. The `Referer` tells that other server which site you're on.

---

## Third-Party Cookies

![w:1000](examples/diagrams/third-party-cookie.svg)

A cookie from the site you're on is **first-party**. A cookie from another server on the page, like an ad company's, is **third-party**. It comes along on every site that shows that company's ads.

---

## 1996: Called a Threat

- February 1996: the group writing the rules for cookies called third-party cookies "a considerable privacy threat" [[5]](#37).
- February 1997: those rules said browsers should not allow third-party cookies, or at least not by default [[5]](#37).
- Netscape and Internet Explorer, the two big browsers, allowed them anyway [[5]](#37).

---

## 2000: Names for the Cookies

DoubleClick was a real `ads.example`: it showed ads on many sites, each one sent from its own servers [[6]](#38). Its cookies showed where a browser had been, but not whose browser it was.

In 1999, it bought Abacus Direct, which had catalog shoppers' names, addresses, and purchases. In early 2000, news of its plan to match the two came out, and in February the FTC opened an investigation [[6, 7]](#38).

On March 2, 2000, its CEO, Kevin O'Connor, said he had made a "mistake by planning to merge names with anonymous user activity across Web sites," and put the plan on hold [[7]](#38).

---

## 2008: Google Buys DoubleClick

In April 2007, Google agreed to buy DoubleClick for $3.1 billion in cash. US regulators approved it that December, and European regulators on March 11, 2008. Google closed the deal later that day [[6]](#38).

---

## 2010: The Like Button

On April 21, 2010, Facebook let any site add a **Like** button [[8]](#38). The button loads from Facebook's servers, like the ad in the [third-party cookie diagram](#19).

In 2015, a report for Belgium's privacy regulator found that each page with one sent Facebook your Facebook cookie and the page's address, whether you clicked it or not. The buttons tracked people without Facebook accounts too [[9]](#38). Facebook said the report had factual inaccuracies [[10]](#38).

---

## An Auction for You

When a page with ads loads, its ad space can be sold on the spot. Ad companies are sent details like where you are, your device, and the page, and they bid. The winner's ad shows up. This is **real-time bidding**, and an ad shown to you in particular is [what advertisers pay for](#2) [[11]](#38).

In 2022, the Irish Council for Civil Liberties estimated that details about the average person in the US were sent out this way 747 times a day [[11]](#38).

---

# Pushback

---

## 2011: Cookie Banners

An EU rule said that from May 25, 2011, a site needed your consent before storing a cookie, unless the cookie was needed for what you asked for, like a cart [[12]](#39).

That's where cookie banners come from.

---

## 2018: GDPR

The EU's **General Data Protection Regulation** (GDPR) took effect on May 25, 2018 [[13]](#39). It covers companies anywhere that serve people in the EU.

- People can ask a company for a copy of the data it has on them, or to delete it.
- Breaking the rules can cost up to €20 million or 4% of the company's worldwide yearly revenue, whichever is higher [[13]](#39).

---

## 2020: Two Browsers

In January 2020, Google said Chrome would phase out third-party cookies within two years [[14]](#39).

Two months later, Apple's Safari started blocking all third-party cookies by default, the first mainstream browser to do so [[15]](#39).

---

## 2021: Ask App Not to Track

Since April 2021, an iPhone app has to ask before tracking you across other companies' apps and websites. The choices are **Ask App Not to Track** and **Allow** [[16]](#39).

In February 2022, Meta, which makes [almost all its money from ads](#2), estimated this would cost its business about $10 billion that year [[17]](#39).

---

## 2023: €1.2 Billion

Meta sent European users' data to its servers in the US, where US government surveillance programs could reach it [[18]](#40).

On May 22, 2023, Ireland's regulator fined Meta €1.2 billion, a record, and ordered it to stop sending EU users' data to the US [[19]](#40).

---

## 2024: Chrome Keeps Them

In July 2024, Google dropped its plan. Instead of blocking third-party cookies, Chrome would ask people whether to keep them [[20]](#40).

In April 2025, Google dropped the prompt too [[21]](#40).

Chrome is made by Google, which bought [DoubleClick](#22) in 2008.

---

# Without Cookies

---

## This Page Counts Too

This course's site counts its visitors with a service called Umami. Open DevTools, click **Network**, and reload this page: requests go to `cloud.umami.is`.

Umami uses no cookies. To tell visitors apart, it turns your IP address and `User-Agent`, both [sent with every request](#5), into an ID, and starts over with new IDs every month [[22]](#40).

---

## Fingerprints

Umami uses two details. Block every cookie, and a page can still read many more: your browser's version, screen size, time zone, language, and others. Together, those can be one of a kind, like a fingerprint.

In 2010, the Electronic Frontier Foundation collected these details from 470,161 browsers. 83.6% were one of a kind [[23]](#40).

---

## What Any Page Can Read

```js
console.log(navigator.userAgent);
console.log(navigator.language);
console.log(Intl.DateTimeFormat().resolvedOptions().timeZone);
console.log(screen.width, screen.height);
```

None of these ask permission. [This page](examples/your-browser.html) shows what yours gives away. Compare it with the person next to you.

---

## Next Up: What Is TypeScript?

[What Is TypeScript?](../19-typescript/lecture.html)

---

## References

<div class="references">

[1] "Meta reports fourth quarter and full year 2025 results," Meta Platforms, Menlo Park, CA, USA, Jan. 2026. [Online]. Available: [https://investor.atmeta.com/investor-news/press-release-details/2026/Meta-Reports-Fourth-Quarter-and-Full-Year-2025-Results/default.aspx](https://investor.atmeta.com/investor-news/press-release-details/2026/Meta-Reports-Fourth-Quarter-and-Full-Year-2025-Results/default.aspx)

[2] "HTTP referer," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/HTTP_referer](https://en.wikipedia.org/wiki/HTTP_referer) (accessed Nov. 28, 2026).

[3] "AOL search log release," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/AOL_search_log_release](https://en.wikipedia.org/wiki/AOL_search_log_release) (accessed Nov. 28, 2026).

[4] M. Barbaro and T. Zeller Jr., "A face is exposed for AOL searcher no. 4417749," _The New York Times_, Aug. 9, 2006. [Online]. Available: [https://www.nytimes.com/2006/08/09/technology/09aol.html](https://www.nytimes.com/2006/08/09/technology/09aol.html)

[5] "HTTP cookie," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/HTTP_cookie](https://en.wikipedia.org/wiki/HTTP_cookie) (accessed Nov. 28, 2026).

</div>

---

## References (cont.)

<div class="references">

[6] "DoubleClick," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/DoubleClick](https://en.wikipedia.org/wiki/DoubleClick) (accessed Nov. 28, 2026).

[7] "Double trouble: DoubleClick and online profiling," Electronic Privacy Information Center, Mar. 2000. [Online]. Available: [https://archive.epic.org/privacy/doubletrouble/](https://archive.epic.org/privacy/doubletrouble/)

[8] "Facebook like button," _Wikipedia_. [Online]. Available: [https://en.wikipedia.org/wiki/Facebook_like_button](https://en.wikipedia.org/wiki/Facebook_like_button) (accessed Dec. 1, 2026).

[9] G. Acar _et al._, "Facebook tracking through social plug-ins," technical report for the Belgian Privacy Commission, v1.1, Jun. 24, 2015. [Online]. Available: [https://web.archive.org/web/20250719121824/https://securehomes.esat.kuleuven.be/~gacar/fb_tracking/fb_plugins.pdf](https://web.archive.org/web/20250719121824/https://securehomes.esat.kuleuven.be/~gacar/fb_tracking/fb_plugins.pdf)

[10] "Facebook tracks all site visitors, violating EU law, report says," _Computerworld_, Mar. 31, 2015. [Online]. Available: [https://www.computerworld.com/article/1641928/facebook-tracks-all-site-visitors-violating-eu-law-report-says.html](https://www.computerworld.com/article/1641928/facebook-tracks-all-site-visitors-violating-eu-law-report-says.html)

[11] "ICCL report on the scale of real-time bidding data broadcasts in the U.S. and Europe," Irish Council for Civil Liberties, May 16, 2022. [Online]. Available: [https://www.iccl.ie/news/iccl-report-on-the-scale-of-real-time-bidding-data-broadcasts-in-the-u-s-and-europe/](https://www.iccl.ie/news/iccl-report-on-the-scale-of-real-time-bidding-data-broadcasts-in-the-u-s-and-europe/)

</div>

---

## References (cont.)

<div class="references">

[12] Directive 2009/136/EC of the European Parliament and of the Council, _Off. J. Eur. Union_, L 337, Nov. 25, 2009. [Online]. Available: [https://eur-lex.europa.eu/eli/dir/2009/136/oj](https://eur-lex.europa.eu/eli/dir/2009/136/oj)

[13] Regulation (EU) 2016/679 (General Data Protection Regulation), _Off. J. Eur. Union_, L 119, Apr. 27, 2016. [Online]. Available: [https://eur-lex.europa.eu/eli/reg/2016/679/oj](https://eur-lex.europa.eu/eli/reg/2016/679/oj)

[14] J. Schuh, "Building a more private web: A path towards making third party cookies obsolete," _Chromium Blog_, Jan. 14, 2020. [Online]. Available: [https://blog.chromium.org/2020/01/building-more-private-web-path-towards.html](https://blog.chromium.org/2020/01/building-more-private-web-path-towards.html)

[15] "Safari in new versions of iOS and macOS includes full third-party cookie blocking," _MacRumors_, Mar. 24, 2020. [Online]. Available: [https://www.macrumors.com/2020/03/24/safari-full-third-party-cookie-blocking](https://www.macrumors.com/2020/03/24/safari-full-third-party-cookie-blocking)

[16] B. Mayo, "What does 'Ask App Not to Track' mean?" _9to5Mac_, Apr. 27, 2021. [Online]. Available: [https://9to5mac.com/2021/04/27/what-does-ask-app-not-to-track-mean/](https://9to5mac.com/2021/04/27/what-does-ask-app-not-to-track-mean/)

[17] "Apple's privacy measures to cost Facebook $10 billion in 2022," _MacRumors_, Feb. 3, 2022. [Online]. Available: [https://www.macrumors.com/2022/02/03/facebook-10-billion-in-2022-apple-measures/](https://www.macrumors.com/2022/02/03/facebook-10-billion-in-2022-apple-measures/)

</div>

---

## References (cont.)

<div class="references">

[18] C. Trueman, "Meta fined $1.3B for violating EU GDPR data transfer rules on privacy," _CSO Online_, May 22, 2023. [Online]. Available: [https://www.csoonline.com/article/575361/meta-fined-13b-for-violating-eu-gdpr-data-transfer-rules-on-privacy.html](https://www.csoonline.com/article/575361/meta-fined-13b-for-violating-eu-gdpr-data-transfer-rules-on-privacy.html)

[19] "Meta fined record €1.2bn by Irish regulator for violating European privacy rules," _The Irish Times_, May 22, 2023. [Online]. Available: [https://www.irishtimes.com/technology/big-tech/2023/05/22/facebook-owner-meta-fined-record-12bn-by-irish-regulator-for-violating-european-privacy-rules](https://www.irishtimes.com/technology/big-tech/2023/05/22/facebook-owner-meta-fined-record-12bn-by-irish-regulator-for-violating-european-privacy-rules)

[20] "Google abandons plans to drop third-party cookies in Chrome," _Computerworld_, Jul. 23, 2024. [Online]. Available: [https://www.computerworld.com/article/3476620/google-abandons-plans-to-drop-third-party-cookies-in-chrome.html](https://www.computerworld.com/article/3476620/google-abandons-plans-to-drop-third-party-cookies-in-chrome.html)

[21] "RIP, Google Privacy Sandbox," _The Register_, Apr. 22, 2025. [Online]. Available: [https://www.theregister.com/2025/04/22/google_privacy_sandbox/](https://www.theregister.com/2025/04/22/google_privacy_sandbox/)

[22] "Metric definitions," Umami documentation. [Online]. Available: [https://docs.umami.is/docs/metric-definitions](https://docs.umami.is/docs/metric-definitions) (accessed Nov. 28, 2026).

[23] P. Eckersley, "How unique is your web browser?" in _Privacy Enhancing Technologies (PETS 2010)_, Berlin, Germany: Springer, 2010, pp. 1–18, doi: [10.1007/978-3-642-14527-8_1](https://doi.org/10.1007/978-3-642-14527-8_1).

</div>
