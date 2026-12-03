import { Link } from 'react-router'

// Turns a slug into a stable hue so every destination gets its own stamp colour.
function hueFor(slug) {
  let h = 0
  for (const ch of slug) h = (h * 31 + ch.charCodeAt(0)) % 360
  return h
}

export default function StampCard({ destination }) {
  const { slug, name, region, shortDescription, imageUrl } = destination
  const hue = hueFor(slug)

  return (
    <Link to={`/destinations/${slug}`} className="stamp-link">
      <article className="stamp">
        <div
          className="stamp-art"
          style={
            imageUrl
              ? { backgroundImage: `url(${imageUrl})` }
              : {
                  background: `linear-gradient(160deg, hsl(${hue} 45% 62%), hsl(${(hue + 40) % 360} 50% 34%))`,
                }
          }
        >
          {!imageUrl && <span className="stamp-initial" aria-hidden="true">{name.charAt(0)}</span>}
          <span className="stamp-region">{region}</span>
        </div>
        <h3>{name}</h3>
        <p>{shortDescription}</p>
      </article>
    </Link>
  )
}
